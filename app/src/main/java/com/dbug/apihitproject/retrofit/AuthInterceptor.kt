package com.dbug.apihitproject.retrofit

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
//    private val secretKey: String,
//    private val publishKey: String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // Add headers
        val newRequest = originalRequest.newBuilder()
//            .addHeader("Authorization", "Bearer $secretKey")   // Secret Key
//            .addHeader("X-Publish-Key", publishKey)            // Publish Key
            .build()

        return chain.proceed(newRequest)
    }
}
