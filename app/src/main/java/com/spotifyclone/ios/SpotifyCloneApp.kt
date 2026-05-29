package com.spotifyclone.ios

import android.app.Application
import com.spotifyclone.ios.di.AppContainer

class SpotifyCloneApp : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
