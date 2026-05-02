package com.example.shivafashionstudio.api

import com.example.shivafashionstudio.model.ServiceModel
import com.example.shivafashionstudio.model.DressMaterial
import com.example.shivafashionstudio.model.MaggamItem
import com.example.shivafashionstudio.model.SareeItem
import com.example.shivafashionstudio.model.SareeVariant
import com.example.shivafashionstudio.model.TailoringItem
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("api/services")
    fun getServices(): Call<List<ServiceModel>>


    @GET("api/maggam")
    fun getMaggamItems(): Call<List<MaggamItem>>


    @GET("api/sarees")
    fun getSarees(): Call<List<SareeItem>>

    @GET("api/sarees/category/{category}")
    fun getSareesByCategory(@Path("category") category: String): Call<List<SareeItem>>

    @GET("api/sarees/{sareeId}/variants")
    fun getSareeVariants(@Path("sareeId") sareeId: Int): Call<List<SareeVariant>>



    @GET("api/dresses")
    fun getDresses(): Call<List<DressMaterial>>

    @GET("api/dresses/sort/{sortOrder}")
    fun getDressesBySort(@Path("sortOrder") sortOrder: String): Call<List<DressMaterial>>

    @GET("api/dresses/price-asc")
    fun getDressesByPrice(): Call<List<DressMaterial>>



    @GET("api/tailoring")
    fun getTailoringServices(): Call<List<TailoringItem>>

}