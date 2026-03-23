package com.recipe.app.data.repository

import com.recipe.app.data.local.dao.FavouriteDao
import com.recipe.app.data.local.entity.toEntity
import com.recipe.app.data.remote.api.MealApi
import com.recipe.app.domain.model.Category
import com.recipe.app.domain.model.Meal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MealRepository @Inject constructor(
    private val api: MealApi,
    private val dao: FavouriteDao
) {
    suspend fun getAllMeals(): Result<List<Meal>> = runCatching {
        api.getMeals().map { it.toDomain() }
    }

    suspend fun getMealsByCategory(category: String): Result<List<Meal>> = runCatching {
        api.getMealsByCategory(category).map { it.toDomain() }
    }

    suspend fun getMealsByArea(area: String): Result<List<Meal>> = runCatching {
        api.getMealsByArea(area).map { it.toDomain() }
    }

    suspend fun getMealById(id: String): Result<Meal?> = runCatching {
        api.getMealById(id).firstOrNull()?.toDomain()
    }

    suspend fun getCategories(): Result<List<Category>> = runCatching {
        api.getCategories().map { it.toDomain() }
    }

    fun getFavourites(): Flow<List<Meal>> =
        dao.getAllFavourites().map { list -> list.map { it.toDomain() } }

    fun isFavourite(id: String): Flow<Boolean> = dao.isFavourite(id)

    suspend fun addFavourite(meal: Meal) = dao.insertFavourite(meal.toEntity())

    suspend fun removeFavourite(id: String) = dao.deleteFavouriteById(id)
}
