package com.spirovski.kentapp

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual val apiBaseUrl: String = "http://192.168.1.58:8000/api/v1/"