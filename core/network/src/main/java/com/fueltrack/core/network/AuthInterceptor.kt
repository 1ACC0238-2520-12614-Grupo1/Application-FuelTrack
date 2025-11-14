package com.fueltrack.core.network
import okhttp3.Interceptor
import okhttp3.Response
class AuthInterceptor(private val tokenProvider: ()-> String?): Interceptor {
  override fun intercept(chain: Interceptor.Chain): Response {
    val t = tokenProvider()
    val req = if (t!=null) chain.request().newBuilder().addHeader("Authorization","Bearer ").build()
              else chain.request()
    return chain.proceed(req)
  }
}
