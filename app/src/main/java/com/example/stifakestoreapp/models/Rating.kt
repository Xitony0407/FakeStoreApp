package com.example.stifakestoreapp.models

import android.provider.Telephony
import kotlinx.serialization.Serializable

@Serializable
data class Rating(
    val rate: Double,
    val count: Int
)
