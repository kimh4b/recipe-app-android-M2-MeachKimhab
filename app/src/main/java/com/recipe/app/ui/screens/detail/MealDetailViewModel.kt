package com.recipe.app.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.app.data.repository.MealRepository
import com.recipe.app.domain.model.Meal
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetailUiState(
    val isLoading: Boolean = true,
    val meal: Meal? = null,
    val isFavourite: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class MealDetailViewModel @Inject constructor(
    private val repository: MealRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mealId: String = checkNotNull(savedStateHandle["mealId"])

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadMeal()
        observeFavourite()
    }

    private fun loadMeal() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = repository.getMealById(mealId)
            val meal = result.getOrNull()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    meal = meal,
                    error = if (meal == null) "Could not load meal" else null
                )
            }
        }
    }

    private fun observeFavourite() {
        viewModelScope.launch {
            repository.isFavourite(mealId).collect { fav ->
                _uiState.update { it.copy(isFavourite = fav) }
            }
        }
    }

    fun toggleFavourite() {
        val meal = _uiState.value.meal ?: return
        viewModelScope.launch {
            if (_uiState.value.isFavourite) {
                repository.removeFavourite(meal.id)
            } else {
                repository.addFavourite(meal)
            }
        }
    }
}
