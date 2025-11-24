package com.example.mipresentacionapp

import android.app.Activity
import android.app.Application
import android.content.Intent
import android.os.Bundle
import android.util.Log

class MusicaAplicacion : Application(), Application.ActivityLifecycleCallbacks {

    private var startedCount = 0

    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(this)
        Log.d("MusicaAplicacion", "App iniciada, callbacks registrados")
    }

    override fun onActivityStarted(activity: Activity) {
        if (startedCount == 0) {
            Log.d("MusicaAplicacion", "Primera Activity visible → iniciar música")
            startService(Intent(this, MusicService::class.java))
        }
        startedCount++
        Log.d("MusicaAplicacion", "onActivityStarted: startedCount=$startedCount (${activity.localClassName})")
    }

    override fun onActivityStopped(activity: Activity) {
        startedCount--
        Log.d("MusicaAplicacion", "onActivityStopped: startedCount=$startedCount (${activity.localClassName})")
        if (startedCount == 0) {
            Log.d("MusicaAplicacion", "No hay Activities visibles → parar música")
            stopService(Intent(this, MusicService::class.java))
        }
    }

    // Callbacks que no usamos pero hay que implementar
    override fun onActivityCreated(a: Activity, b: Bundle?) {}
    override fun onActivityResumed(a: Activity) {}
    override fun onActivityPaused(a: Activity) {}
    override fun onActivitySaveInstanceState(a: Activity, outState: Bundle) {}
    override fun onActivityDestroyed(a: Activity) {}
}
