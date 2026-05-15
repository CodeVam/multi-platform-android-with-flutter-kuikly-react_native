package com.balanzhang.myapp.activity

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.ComponentActivity
import com.balanzhang.myapp.R
import com.tencent.kuikly.core.render.android.expand.KuiklyBaseView
import com.tencent.kuikly.core.render.android.expand.KuiklyRenderViewBaseDelegatorDelegate

class KuiklyViewActivity : ComponentActivity() {

  private var kuiklyView: KuiklyBaseView? = null

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_kuikly_view)
    val rootView = findViewById<ViewGroup>(R.id.kuikly_view)
    // 实例化Kuikly委托者类
    val delegate = object : KuiklyRenderViewBaseDelegatorDelegate {
      // any implement……
    }
    // 创建KuiklyBaseView并附加到容器
    kuiklyView = KuiklyBaseView(this, delegate)
    // 加载Kuikly页面：contextCode传空字符串，pageName为页面名称，pageData为页面参数
    kuiklyView?.onAttach("", "home", mapOf())
    rootView.addView(kuiklyView)
  }

  override fun onPause() {
    super.onPause()
    kuiklyView?.onPause()
  }

  override fun onResume() {
    super.onResume()
    kuiklyView?.onResume()
  }

  override fun onDestroy() {
    super.onDestroy()
    kuiklyView?.onDetach()
  }
}
