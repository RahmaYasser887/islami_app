package com.company.islami.datasource

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiManager {
   companion object{
       private var retrofit : Retrofit?=null
       private fun getRetrofitInstance():Retrofit{
           if(retrofit==null){
               retrofit=Retrofit.Builder().baseUrl("https://mp3quran.net/api/v3")
                   .addConverterFactory(GsonConverterFactory.create()).build()
           }
           return retrofit!!
       }
       fun getWebServices():WebServices{
            return getRetrofitInstance().create(WebServices::class.java)
       }
   }

}