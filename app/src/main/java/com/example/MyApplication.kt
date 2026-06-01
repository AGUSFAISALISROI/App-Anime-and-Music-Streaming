package com.example

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import okhttp3.Dns
import okhttp3.OkHttpClient
import java.net.InetAddress
import java.net.UnknownHostException

class MyApplication : Application(), ImageLoaderFactory {
    override fun newImageLoader(): ImageLoader {
        val safeOkHttpClient = OkHttpClient.Builder()
            .dns(object : Dns {
                override fun lookup(hostname: String): List<InetAddress> {
                    try {
                        return Dns.SYSTEM.lookup(hostname)
                    } catch (e: SecurityException) {
                        throw UnknownHostException("SecurityException in DNS lookup: ${e.message}").apply {
                            initCause(e)
                        }
                    }
                }
            })
            .build()

        return ImageLoader.Builder(this)
            .okHttpClient(safeOkHttpClient)
            .build()
    }
}
