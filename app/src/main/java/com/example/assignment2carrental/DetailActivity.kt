package com.example.assignment2carrental

import android.os.Bundle
import android.widget.*
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.slider.Slider
import com.google.android.material.snackbar.Snackbar

class DetailActivity : AppCompatActivity() {
    private var rentalDays = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        if (savedInstanceState != null) {
            rentalDays = savedInstanceState.getInt("SAVED_RENTAL_DAYS", 1)
        }

        onBackPressedDispatcher.addCallback(this) {
            Toast.makeText(this@DetailActivity, "Booking Cancelled", Toast.LENGTH_SHORT).show()
            finish()
        }

        val car = intent.getParcelableExtra<Car>("CAR_DATA")
        val tvTotal = findViewById<TextView>(R.id.tvTotalCost)
        val slider = findViewById<Slider>(R.id.sliderDays)

        car?.let {
            findViewById<TextView>(R.id.tvDetailName).text = it.name
            findViewById<ImageView>(R.id.ivDetailCar).setImageResource(it.imageResId)

            slider.value = rentalDays.toFloat()
            updateCostDisplay(tvTotal, it.dailyRentalCost)
        }

        slider.addOnChangeListener { _, value, _ ->
            rentalDays = value.toInt()
            updateCostDisplay(tvTotal, car?.dailyRentalCost ?: 0)
        }

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val totalCost = rentalDays * (car?.dailyRentalCost ?: 0)

            if (totalCost > 400) {
                Toast.makeText(this, "Error: Limit exceeded (Max 400)", Toast.LENGTH_SHORT).show()
            } else if (totalCost > CarRepository.userCredits) {
                Snackbar.make(it, "Insufficient balance!", Snackbar.LENGTH_LONG).show()
            } else {
                car?.let { selectedCar ->
                    CarRepository.updateAfterRental(selectedCar.id, totalCost)
                    Toast.makeText(this, "Rented successfully!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("SAVED_RENTAL_DAYS", rentalDays)
    }

    private fun updateCostDisplay(tvTotal: TextView, dailyCost: Int) {
        val total = rentalDays * dailyCost
        tvTotal.text = "Total Cost: $total Credits"

        if (total > 400) tvTotal.setTextColor(android.graphics.Color.RED)
        else tvTotal.setTextColor(android.graphics.Color.BLACK)
    }
}