package com.recipe.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.recipe.app.domain.model.Meal

@Entity(tableName = "favourite_meals")
data class FavouriteMealEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val area: String,
    val instructions: String,
    val thumbnail: String,
    val tags: String?,
    val youtube: String?,
    val source: String?,
    val ingredientsJson: String // stored as "ing1|meas1||ing2|meas2"
) {
    fun toDomain(): Meal {
        val ingredients = ingredientsJson
            .split("||")
            .filter { it.isNotBlank() }
            .map { part ->
                val split = part.split("|")
                (split.getOrNull(0) ?: "") to (split.getOrNull(1) ?: "")
            }
        return Meal(
            id = id,
            name = name,
            category = category,
            area = area,
            instructions = instructions,
            thumbnail = thumbnail,
            tags = tags,
            youtube = youtube,
            source = source,
            ingredients = ingredients,
            isFavourite = true
        )
    }
}

fun Meal.toEntity(): FavouriteMealEntity {
    val ingredientsJson = ingredients.joinToString("||") { "${it.first}|${it.second}" }
    return FavouriteMealEntity(
        id = id,
        name = name,
        category = category,
        area = area,
        instructions = instructions,
        thumbnail = thumbnail,
        tags = tags,
        youtube = youtube,
        source = source,
        ingredientsJson = ingredientsJson
    )
}
