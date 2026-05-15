package com.balanzhang.myapp.activity

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import java.util.Locale.getDefault

class FlutterPageActivity : FlutterActivity() {
    companion object {
        private const val CHANNEL = "com.example/battery"
    }

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL)
            .setMethodCallHandler { call, result ->
                    if (call.method == "openActivity") {
                        val param = call.argument("id") ?: ""
                        when(param.lowercase(getDefault())) {
                            "main" -> startActivity(Intent(this, MainActivity::class.java).apply {
                                putExtra("id", param)
                            }).let { result.success(null) }
                            "second" -> startActivity(Intent(this, SecondActivity::class.java).apply {
                                putExtra("id", param)
                            }).let { result.success(null) }
                            "webview" -> startActivity(Intent(this, WebViewActivity::class.java).apply {
                                putExtra("id", param)
                            }).let { result.success(null) }
                            "page" -> startActivity(Intent(this, FlutterPageActivity::class.java).apply {
                                putExtra("id", param)
                            }).let { result.success(null) }
                            "fragment" -> startActivity(Intent(this, FlutterFragmentActivity::class.java).apply {
                                putExtra("id", param)
                            }).let { result.success(null) }
                            else -> {
                                result.error("error", "call error: $param", null)
                            }
                        }
                    }
            }
    }

    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        startActivity(
            withCachedEngine("engine_home").build(this)
        )
    }
}

@Composable
fun MyButton(onClick: () -> Unit) {
    Button (onClick = onClick) {
        Text("Launch Flutter!")
    }
}
