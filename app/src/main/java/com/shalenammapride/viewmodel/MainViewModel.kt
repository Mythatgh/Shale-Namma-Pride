package com.shalenammapride.viewmodel

import androidx.lifecycle.ViewModel
import com.shalenammapride.models.Feedback
import com.shalenammapride.models.Meal
import com.shalenammapride.repository.FirebaseRepository

class MainViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    fun uploadMeal(meal: Meal) {
        repository.uploadMeal(meal)
    }

    fun submitFeedback(feedback: Feedback) {
        repository.submitFeedback(feedback)
    }
}