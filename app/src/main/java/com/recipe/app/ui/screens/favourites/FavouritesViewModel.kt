package com.recipe.app.ui.screens.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.app.data.repository.MealRepository
import com.recipe.app.domain.model.Meal
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavouritesUiState(
    val meals: List<Meal> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    val uiState: StateFlow<FavouritesUiState> = repository.getFavourites()
        .map { FavouritesUiState(meals = it, isLoading = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = FavouritesUiState()
        )

    fun removeFavourite(id: String) {
        viewModelScope.launch {
            repository.removeFavourite(id)
        }
    }
}
