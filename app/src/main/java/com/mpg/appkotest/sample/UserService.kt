package com.mpg.appkotest.sample

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class UserService {
    fun getRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun getUserApi(retrofit: Retrofit): UserApi = retrofit.create(UserApi::class.java)
}
