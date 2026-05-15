package com.balanzhang.myapp.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.awesomeproject.RNActivity

class ReactNativeFragmentActivity : AppCompatActivity () {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    jumpToRNActivity()
  }

  private fun jumpToRNActivity() {
    try {
      RNActivity.start(this)
    } catch (e: Exception) {
      e.printStackTrace()
    }
  }
}