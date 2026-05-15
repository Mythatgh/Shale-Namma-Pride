package com.shalenammapride.models

data class Feedback(
    var feedbackId: String = "",
    var message: String = "",
    var anonymous: Boolean = false
)