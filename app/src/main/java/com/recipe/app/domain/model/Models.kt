package com.recipe.app.domain.model

data class Meal(
    val id: String,
    val name: String,
    val category: String,
    val area: String,
    val instructions: String,
    val thumbnail: String,
    val tags: String?,
    val youtube: String?,
    val source: String?,
    val ingredients: List<Pair<String, String>>, // ingredient to measure
    val isFavourite: Boolean = false
)

data class Category(
    val id: String,
    val name: String,
    val thumbnail: String,
    val description: String
)

data class Area(
    val name: String
)
