package com.recipe.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.app.data.repository.MealRepository
import com.recipe.app.domain.model.Category
import com.recipe.app.domain.model.Meal
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val popularMeals: List<Meal> = emptyList(),
    val randomMeal: Meal? = null,
    val categories: List<Category> = emptyList(),
    val areas: List<String> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)

            val mealsResult = repository.getAllMeals()
            val categoriesResult = repository.getCategories()

            val meals = mealsResult.getOrElse { emptyList() }
            val categories = categoriesResult.getOrElse { emptyList() }

            val areas = meals.map { it.area }.filter { it.isNotBlank() }.distinct().sorted()
            val popular = meals.take(10)
            val random = meals.shuffled().firstOrNull()

            _uiState.value = HomeUiState(
                isLoading = false,
                popularMeals = popular,
                randomMeal = random,
                categories = categories,
                areas = areas,
                error = if (meals.isEmpty()) "Failed to load meals" else null
            )
        }
    }
}
