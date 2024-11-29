@file:Suppress("DEPRECATION")

package com.slideshow.maker.utils

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import java.io.IOException
import java.net.ServerSocket
import java.util.*


object NetworkUtils {
    @SuppressLint("MissingPermission")
    fun isNetworkAvailable(context: Context?): Boolean {
        if (context == null) return false
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val capabilities =
                connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
            if (capabilities != null) {
                when {
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                        return true
                    }

                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                        return true
                    }

                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                        return true
                    }
                }
            }
        } else {
            val activeNetworkInfo = connectivityManager.activeNetworkInfo
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected) {
                return true
            }
        }
        return false
    }


    fun nextFreePort(port: Int, size: Int): Int {
        val random = Random()
        var nextInt = random.nextInt(size)
        while (true) {
            val result = nextInt + port
            if (isLocalPortFree(result)) {
                return result
            }
            nextInt = random.nextInt(size)
        }
    }

    private fun isLocalPortFree(i: Int): Boolean {
        return try {
            ServerSocket(i).close()
            true
        } catch (unused: IOException) {
            false
        }
    }
}