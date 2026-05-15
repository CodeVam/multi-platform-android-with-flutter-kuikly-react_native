package com.balanzhang.myapp.lib

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavController
import com.balanzhang.myapp.activity.FlutterFragmentActivity
import com.balanzhang.myapp.activity.FlutterPageActivity
import com.balanzhang.myapp.activity.KuiklyRenderActivity
import com.balanzhang.myapp.activity.KuiklyViewActivity
import com.balanzhang.myapp.activity.ReactNativeFragmentActivity
import com.balanzhang.myapp.activity.SecondActivity
import com.balanzhang.myapp.activity.WebViewActivity

// ============ 路由定义 ============
sealed class NavTarget {
    // 第一个Activity路由
    data object Home : NavTarget()
    data class Detail(val id: Int) : NavTarget()
    data object Settings : NavTarget()

    // 第二个Activity路由
    data object SecondActivity : NavTarget()
    data class SecondDetail(val msg: String = "") : NavTarget()

    // 第三个Activity路由
    data class WebView(val url: String) : NavTarget()

    data object FlutterPageActivity : NavTarget()
    data object FlutterFragmentActivity : NavTarget()
    data object KuiklyRenderActivity : NavTarget()
    data object KuiklyViewActivity : NavTarget()
    data object ReactNativeFragmentActivity : NavTarget()
}

// ============ 统一导航器 ============
class Navigator(
    private val context: Context,
    private val navController: NavController
) {
    fun navigateTo(target: NavTarget) {
        when (target) {
            // --- Compose 内部路由 ---
            is NavTarget.Home -> navController.navigate("home")
            is NavTarget.Detail -> navController.navigate("detail/${target.id}")
            is NavTarget.Settings -> navController.navigate("settings")

            // --- 跨 Activity ---
            is NavTarget.SecondActivity -> {
                context.startActivity(Intent(context, SecondActivity::class.java))
            }
            is NavTarget.SecondDetail -> {
                navController.navigate("second_detail/${target.msg}")
            }
            is NavTarget.WebView -> {
                val intent = Intent(context, WebViewActivity::class.java).apply {
                    putExtra("url", target.url)
                }
                context.startActivity(intent)
            }
            is NavTarget.FlutterPageActivity -> {
                context.startActivity(Intent(context, FlutterPageActivity::class.java))
            }
            is NavTarget.FlutterFragmentActivity -> {
                context.startActivity(Intent(context, FlutterFragmentActivity::class.java))
            }
            is NavTarget.KuiklyRenderActivity -> {
                context.startActivity(Intent(context, KuiklyRenderActivity::class.java))
            }

            is NavTarget.KuiklyViewActivity -> {
                context.startActivity(Intent(context, KuiklyViewActivity::class.java))
            }

            is NavTarget.ReactNativeFragmentActivity -> {
                context.startActivity(Intent(context, ReactNativeFragmentActivity::class.java))
            }

        }
    }

    fun goBack() {
        if (!navController.popBackStack()) {
            // 如果 Compose 栈已空，结束当前 Activity
            (context as? Activity)?.finish()
        }
    }
}

// ============ CompositionLocal 提供全局 Navigator ============
val LocalNavigator = staticCompositionLocalOf<Navigator> {
    error("No Navigator provided")
}
