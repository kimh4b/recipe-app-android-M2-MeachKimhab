package com.recipe.app.ui.screens.explore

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

data class ExploreUiState(
    val isLoading: Boolean = true,
    val categories: List<Category> = emptyList(),
    val meals: List<Meal> = emptyList(),
    val selectedCategory: String = "",
    val error: String? = null
)

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    private var allMeals: List<Meal> = emptyList()

    init {
        loadData()
    }

    fun loadData(preselectedCategory: String = "") {
        viewModelScope.launch {
            _uiState.value = ExploreUiState(isLoading = true)
            val mealsResult = repository.getAllMeals()
            val categoriesResult = repository.getCategories()

            allMeals = mealsResult.getOrElse { emptyList() }
            val categories = categoriesResult.getOrElse { emptyList() }

            val selected = if (preselectedCategory.isNotBlank() &&
                categories.any { it.name == preselectedCategory }
            ) preselectedCategory else ""

            val filtered = if (selected.isBlank()) allMeals else allMeals.filter { it.category == selected }

            _uiState.value = ExploreUiState(
                isLoading = false,
                categories = categories,
                meals = filtered,
                selectedCategory = selected,
                error = if (allMeals.isEmpty()) "Failed to load data" else null
            )
        }
    }

    fun selectCategory(category: String) {
        val newSelected = if (_uiState.value.selectedCategory == category) "" else category
        val filtered = if (newSelected.isBlank()) allMeals else allMeals.filter { it.category == newSelected }
        _uiState.value = _uiState.value.copy(
            selectedCategory = newSelected,
            meals = filtered
        )
    }
}
