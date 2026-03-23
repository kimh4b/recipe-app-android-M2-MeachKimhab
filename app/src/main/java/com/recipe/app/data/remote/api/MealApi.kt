package com.recipe.app.data.remote.api

import com.recipe.app.data.remote.dto.CategoryDto
import com.recipe.app.data.remote.dto.MealDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApi {

    @GET("meals")
    suspend fun getMeals(): List<MealDto>

    @GET("meals")
    suspend fun getMealsByCategory(
        @Query("strCategory") category: String
    ): List<MealDto>

    @GET("meals")
    suspend fun getMealsByArea(
        @Query("strArea") area: String
    ): List<MealDto>

    @GET("meals")
    suspend fun getMealById(
        @Query("id") id: String
    ): List<MealDto>

    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>
}
