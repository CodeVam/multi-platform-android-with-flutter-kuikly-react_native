package com.balanzhang.myapp.lib

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import com.tencent.kuikly.core.render.android.expand.KuiklyRenderViewBaseDelegator
import com.tencent.kuikly.core.render.android.expand.KuiklyRenderViewBaseDelegatorDelegate

open class ContextCodeHandler(
    private val activity: Activity,
    private val pageName: String
) {
    lateinit var kuiklyRenderViewDelegator: KuiklyRenderViewBaseDelegator
    private var errorView: View? = null
    private var loadingView: View? = null
    private var isPageLoaded = false
    fun initContextHandler(): KuiklyRenderViewBaseDelegator {
        val delegate = object : KuiklyRenderViewBaseDelegatorDelegate {
            // 实现所有适配器...
        }
        kuiklyRenderViewDelegator = KuiklyRenderViewBaseDelegator(activity as KuiklyRenderViewBaseDelegatorDelegate)
        return kuiklyRenderViewDelegator
    }
    fun openPage(container: ViewGroup, pageName: String, pageData: Map<String, Any>) {
        kuiklyRenderViewDelegator.onAttach(container, "", pageName, pageData)
    }
    fun onPageLoadComplete(success: Boolean, error: String?, mode: Int) {
        // 处理加载完成
    }
}