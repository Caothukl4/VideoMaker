package com.slideshow.maker.base

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

open class MakerActivity : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WorkingManager.addActivity(this)
    }

    override fun onDestroy() {
        super.onDestroy()
        WorkingManager.removeActivity(this)
    }

    fun openActivity(pClass: Class<out Activity>) {
        openActivity(pClass, null)
    }

    fun openActivity(pClass: Class<out Activity>, isFinish: Boolean) {
        openActivity(pClass)
        if (isFinish) {
            (this as Activity).finish()
        }
    }

    fun openActivity(pClass: Class<out Activity>, bundle: Bundle?) {
        val intent = Intent(this, pClass)
        if (bundle != null) {
            intent.putExtras(bundle)
        }
        startActivity(intent)
    }

}
