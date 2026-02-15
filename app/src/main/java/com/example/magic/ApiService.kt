package com.example.magic

import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("AttendanceAction.zp?mode=punchOut&latitude=17.436693859975854&longitude=78.37588103394714&accuracy=35")
    fun punchOut(
        @Field("conreqcsr") conreqcsr: String,
    ): Call<ResponseBody>


    @FormUrlEncoded
    @POST("AttendanceAction.zp?mode=punchIn&latitude=17.436693859975854&longitude=78.37588103394714&accuracy=35")
    fun punchIn(
        @Field("conreqcsr") conreqcsr: String,
    ): Call<ResponseBody>
}
