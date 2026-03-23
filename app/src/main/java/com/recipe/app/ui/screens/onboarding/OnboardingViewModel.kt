package com.recipe.app.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.app.utils.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {
    val onboardingDone = preferencesManager.isOnboardingDone

    fun setOnboardingDone() {
        viewModelScope.launch {
            preferencesManager.setOnboardingDone()
        }
    }
}
