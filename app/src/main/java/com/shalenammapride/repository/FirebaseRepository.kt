package com.shalenammapride.repository

import com.google.firebase.database.FirebaseDatabase
import com.shalenammapride.models.Feedback
import com.shalenammapride.models.Meal

class FirebaseRepository {

    private val database = FirebaseDatabase.getInstance().reference

    fun uploadMeal(meal: Meal) {
        database.child("meals")
            .child(meal.mealId)
            .setValue(meal)
    }

    fun submitFeedback(feedback: Feedback) {
        database.child("feedback")
            .child(feedback.feedbackId)
            .setValue(feedback)
    }
}