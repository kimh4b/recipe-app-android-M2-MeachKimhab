package com.recipe.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.recipe.app.domain.model.Category
import com.recipe.app.domain.model.Meal

data class IngredientDto(
    val ingredient: String = "",
    val measure: String = ""
)

data class MealDto(
    val id: String = "",
    val meal: String = "",
    val category: String = "",
    val area: String = "",
    val instructions: String = "",
    @SerializedName("meal_thumb") val mealThumb: String = "",
    val tags: String? = null,
    val youtube: String? = null,
    @SerializedName("source_url") val sourceUrl: String? = null,
    val ingredients: List<IngredientDto> = emptyList()
) {
    fun toDomain(): Meal {
        return Meal(
            id = id,
            name = meal,
            category = category,
            area = area,
            instructions = instructions,
            thumbnail = mealThumb,
            tags = tags,
            youtube = youtube,
            source = sourceUrl,
            ingredients = ingredients.map { it.ingredient to it.measure }
        )
    }
}

data class CategoryDto(
    val id: String = "",
    val category: String = "",
    @SerializedName("category_thumb") val categoryThumb: String = "",
    @SerializedName("category_description") val categoryDescription: String = ""
) {
    fun toDomain(): Category {
        return Category(
            id = id,
            name = category,
            thumbnail = categoryThumb,
            description = categoryDescription
        )
    }
}