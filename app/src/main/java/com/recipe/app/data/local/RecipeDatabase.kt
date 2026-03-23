package com.recipe.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.recipe.app.data.local.dao.FavouriteDao
import com.recipe.app.data.local.entity.FavouriteMealEntity

@Database(
    entities = [FavouriteMealEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RecipeDatabase : RoomDatabase() {
    abstract fun favouriteDao(): FavouriteDao
}
