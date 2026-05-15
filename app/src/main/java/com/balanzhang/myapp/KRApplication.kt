package com.balanzhang.myapp

import android.app.Application
import android.content.Intent
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.embedding.engine.dart.DartExecutor
import io.flutter.plugin.common.MethodChannel
import java.util.Locale.getDefault

class KRApplication : Application() {

    init {
        application = this
    }

    companion object {
        lateinit var application: Application
    }

    private var flutterEngine: FlutterEngine? = null


    override fun onCreate() {
        super.onCreate()

        flutterEngine = FlutterEngine(this)

        flutterEngine?.navigationChannel?.setInitialRoute("/flutter")

        flutterEngine?.dartExecutor?.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )

        FlutterEngineCache
            .getInstance()
            .put("engine_home", flutterEngine)
    }
}