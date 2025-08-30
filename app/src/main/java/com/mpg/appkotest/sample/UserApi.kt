package com.mpg.appkotest.sample

import com.mpg.appkotest.sample.model.UserModelItem
import retrofit2.http.GET
import retrofit2.http.POST

interface UserApi {
    @GET("/users")
    suspend fun getUsers(): List<UserModelItem>

    @POST("/add")
    suspend fun addUser(user: UserModelItem): UserModelItem
}