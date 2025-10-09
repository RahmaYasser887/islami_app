package com.company.islami.datasource

import retrofit2.http.GET

interface WebServices {
    @GET
    suspend fun getRadios():RadioResponse
}