package com.mpg.appkotest.sample

import com.mpg.appkotest.sample.model.UserModelItem
import retrofit2.Retrofit

class UserRepository(private val service: UserService) {

    suspend fun getUserList(retrofit: Retrofit = service.getRetrofit()): List<UserModelItem> {
//        return try {
           return service.getUserApi(retrofit).getUsers()
//        } catch (e: Exception) {
//            e.printStackTrace()
//            emptyList<UserModelItem>()
//        }
    }
}