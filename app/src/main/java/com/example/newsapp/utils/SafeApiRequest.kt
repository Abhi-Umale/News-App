package com.example.newsapp.utils

import android.util.Log
import org.json.JSONException
import org.json.JSONObject

abstract class SafeApiRequest {

    suspend fun <T : Any> safeApiRequest(call: suspend () -> retrofit2.Response<T>): T {
        val response = call.invoke()
        if (response.isSuccessful){
            return response.body()!!
        }else{
            val responseErr = response.errorBody()?.string()
            val message = StringBuilder()
            responseErr.let {
                try {
                    message.append(JSONObject(it).getString("error"))
                }catch (e: JSONException){
                }
            }
            Log.d("TAG", "safeApiRequest: ${message.toString()}")
            throw Exception(message.toString())
        }
    }
}