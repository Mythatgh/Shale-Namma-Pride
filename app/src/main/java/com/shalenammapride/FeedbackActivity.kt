package com.shalenammapride

import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.shalenammapride.models.Feedback
import com.shalenammapride.viewmodel.MainViewModel

class FeedbackActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        val etFeedback = findViewById<EditText>(R.id.etFeedback)
        val anonymous = findViewById<CheckBox>(R.id.cbAnonymous)

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {

            val feedback = Feedback(
                feedbackId = System.currentTimeMillis().toString(),
                message = etFeedback.text.toString(),
                anonymous = anonymous.isChecked
            )

            viewModel.submitFeedback(feedback)

            Toast.makeText(this, "Feedback Submitted", Toast.LENGTH_SHORT).show()
        }
    }
}