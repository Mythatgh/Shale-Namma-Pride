package com.shalenammapride

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.shalenammapride.models.Meal
import com.shalenammapride.viewmodel.MainViewModel

class MealActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal)

        val etMenu = findViewById<EditText>(R.id.etMenu)

        findViewById<Button>(R.id.btnUpload).setOnClickListener {

            val meal = Meal(
                mealId = System.currentTimeMillis().toString(),
                menu = etMenu.text.toString(),
                imageUrl = "",
                date = "2026-05-16"
            )

            viewModel.uploadMeal(meal)

            Toast.makeText(this, "Meal Uploaded", Toast.LENGTH_SHORT).show()
        }
    }
}