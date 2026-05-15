package com.balanzhang.myapp

import android.app.Application
import android.content.Intent
import com.balanzhang.myapp.activity.FlutterFragmentActivity
import com.balanzhang.myapp.activity.FlutterPageActivity
import com.balanzhang.myapp.activity.MainActivity
import com.balanzhang.myapp.activity.SecondActivity
import com.balanzhang.myapp.activity.WebViewActivity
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
        private const val CHANNEL = "com.balanzhang.flutter_module"
    }

    private var flutterEngine: FlutterEngine? = null

    private fun start(cls: Class<*>, param: String) {
        Intent(this, cls).apply {
            putExtra("id", param)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }.let {
            startActivity(it)
        }
    }

    override fun onCreate() {
        super.onCreate()

        val self = this;
        flutterEngine = FlutterEngine(this)

        flutterEngine?.navigationChannel?.setInitialRoute("/flutter")

        flutterEngine?.dartExecutor?.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )

        flutterEngine?.dartExecutor?.binaryMessenger?.let {
            MethodChannel(it, CHANNEL)
                .setMethodCallHandler { call, result ->
                    if (call.method == "openActivity") {
                        val param = call.argument("id") ?: ""
                        when(param.lowercase(getDefault())) {
                            "main" -> self.start(MainActivity::class.java, param).let { result.success(null) }
                            "second" -> self.start(SecondActivity::class.java, param).let { result.success(null) }
                            "webview" -> self.start(WebViewActivity::class.java, param).let { result.success(null) }
                            "page" -> self.start(FlutterPageActivity::class.java, param).let { result.success(null) }
                            "fragment" -> self.start(FlutterFragmentActivity::class.java, param).let { result.success(null) }
                            else -> {
                                result.error("error", "call error: $param", null)
                            }
                        }
                    }
                }
        }

        FlutterEngineCache
            .getInstance()
            .put("engine_home", flutterEngine)
    }
}