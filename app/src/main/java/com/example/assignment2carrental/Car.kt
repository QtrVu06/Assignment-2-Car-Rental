package com.example.assignment2carrental

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Car(
    val id: Int,
    val name: String,
    val model: String,
    val year: Int,
    val rating: Float,
    val kilometers: Int,
    val dailyRentalCost: Int,
    val imageResId: Int,
) : Parcelable