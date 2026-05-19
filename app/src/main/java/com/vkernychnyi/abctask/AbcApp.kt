package com.vkernychnyi.abctask

import android.app.Application
import com.vkernychnyi.abctask.di.AppModule
import com.vkernychnyi.abctask.di.AppModuleImpl

class AbcApp : Application() {

    lateinit var appModule: AppModule
        private set

    override fun onCreate() {
        super.onCreate()
        appModule = AppModuleImpl(this)
    }
}