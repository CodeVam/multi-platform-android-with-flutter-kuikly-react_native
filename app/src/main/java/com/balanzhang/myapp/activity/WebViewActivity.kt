package com.balanzhang.myapp.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.http.SslError
import android.os.Bundle
import android.view.View
import android.webkit.SslErrorHandler
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.net.toUri
import com.balanzhang.myapp.databinding.ActivityWebviewBinding
import java.io.ByteArrayInputStream

class WebViewActivity : ComponentActivity() {
    private lateinit var binding: ActivityWebviewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupWebView()
        setupBackHandling()
        loadUrl(intent.getStringExtra("url") ?: "https://example.com")
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        binding.webView.apply {
            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                useWideViewPort = true
                loadWithOverviewMode = true
                builtInZoomControls = true
                displayZoomControls = false
                setSupportZoom(true)
                allowFileAccess = false
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            }
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView, request: WebResourceRequest
                ): Boolean {
                    val url = request.url.toString()
                    val scheme = url.toUri().scheme ?: return false
                    return when (scheme) {
                        "http", "https" -> false
                        "myapp" -> {
                            true
                        }
                        "tel" -> {
                            dialPhoneNumber(url.removePrefix("tel:"))
                            true
                        }
                        "mailto" -> {
                            composeEmail(url.removePrefix("mailto:"))
                            true
                        }
                        else -> {
                            openExternalApp(url)
                            false
                        }
                    }
                }

                override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse? {
                    val url = request.url.toString()
                    if (url.startsWith("myapp://")) {
                        // 自定义响应返回给 JS
                        return WebResourceResponse("application/json", "UTF-8",
                            ByteArrayInputStream("""{"code":0}""".toByteArray()))
                    }
                    return null
                }

                override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                    binding.progressBar.visibility = View.VISIBLE
                }
                override fun onPageFinished(view: WebView, url: String) {
                    binding.progressBar.visibility = View.GONE
                }
                override fun onReceivedSslError(
                    view: WebView, handler: SslErrorHandler, error: SslError
                ) {
                    handler.cancel() // 生产环境不应忽略证书错误
                }
            }
            webChromeClient = object : WebChromeClient() {
                override fun onProgressChanged(view: WebView, progress: Int) {
                    binding.progressBar.progress = progress
                }
            }
        }
    }
    private fun dialPhoneNumber(phone: String) {
        Intent(Intent.ACTION_DIAL, "tel:$phone".toUri()).also {
            if (it.resolveActivity(packageManager) != null) {
                startActivity(it)
            }
        }
    }
    private fun composeEmail(email: String) {
        Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            if (resolveActivity(packageManager) != null) {
                startActivity(this)
            }
        }
    }
    private fun openExternalApp(url: String) {
        Intent(Intent.ACTION_VIEW, url.toUri()).also {
            if (it.resolveActivity(packageManager) != null) {
                startActivity(it)
            }
        }
    }
    private fun setupBackHandling() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if (binding.webView.canGoBack()) {
                    binding.webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun loadUrl(url: String) {
        binding.webView.loadUrl(url)
    }
}
