package com.vkernychnyi.abctask.core.util

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import android.util.LruCache
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.runInterruptible
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.ConcurrentHashMap

const val RAM_CACHE_DIVIDER = 1024
const val CACHE_PROPORTION = 8
const val NETWORK_TIMEOUT = 5000

object SimpleImageCache {
    private val maxMemory = (Runtime.getRuntime().maxMemory() / RAM_CACHE_DIVIDER).toInt()
    private val cacheSize = maxMemory / CACHE_PROPORTION

    val memoryCache = object : LruCache<String, Bitmap>(cacheSize) {
        override fun sizeOf(key: String, bitmap: Bitmap): Int {
            return bitmap.byteCount / RAM_CACHE_DIVIDER
        }
    }

    val inFlightRequests = ConcurrentHashMap<String, Deferred<Bitmap?>>()
    val imageLoaderScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
}

suspend fun loadBitmapFromNetwork(imageUrl: String): Bitmap? {
    SimpleImageCache.memoryCache.get(imageUrl)?.let { return it }

    val deferred = SimpleImageCache.inFlightRequests.getOrPut(imageUrl) {
        SimpleImageCache.imageLoaderScope.async {
            try {
                performDownload(imageUrl)
            } finally {
                SimpleImageCache.inFlightRequests.remove(imageUrl)
            }
        }
    }

    return deferred.await()
}

private suspend fun performDownload(imageUrl: String): Bitmap? {
    return runInterruptible(Dispatchers.IO) {
        var connection: HttpURLConnection? = null
        try {
            val url = URL(imageUrl)
            connection = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = NETWORK_TIMEOUT
                readTimeout = NETWORK_TIMEOUT
                doInput = true
            }

            connection.inputStream.use { inputStream ->
                val bitmap = BitmapFactory.decodeStream(inputStream)

                if (bitmap != null) {
                    SimpleImageCache.memoryCache.put(imageUrl, bitmap)
                }
                bitmap
            }
        } catch (e: Exception) {
            Log.e("ImageLoader", "Error: $imageUrl", e)
            null
        } finally {
            connection?.disconnect()
        }
    }
}