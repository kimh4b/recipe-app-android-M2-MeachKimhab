package com.recipe.app.data.local.dao

import androidx.room.*
import com.recipe.app.data.local.entity.FavouriteMealEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteDao {

    @Query("SELECT * FROM favourite_meals")
    fun getAllFavourites(): Flow<List<FavouriteMealEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavourite(meal: FavouriteMealEntity)

    @Delete
    suspend fun deleteFavourite(meal: FavouriteMealEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_meals WHERE id = :id)")
    fun isFavourite(id: String): Flow<Boolean>

    @Query("DELETE FROM favourite_meals WHERE id = :id")
    suspend fun deleteFavouriteById(id: String)
}
