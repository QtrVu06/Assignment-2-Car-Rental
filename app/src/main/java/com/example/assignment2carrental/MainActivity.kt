package com.example.assignment2carrental

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.materialswitch.MaterialSwitch

class MainActivity : AppCompatActivity() {
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt("SAVED_INDEX", 0)
        }

        val switchDark = findViewById<MaterialSwitch>(R.id.switchDarkMode)
        switchDark.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        val searchView = findViewById<androidx.appcompat.widget.SearchView>(R.id.searchView)

        searchView.setOnQueryTextListener(object :
            androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                CarRepository.displayCars = CarRepository.availableCars.filter {
                    it.name.contains(newText ?: "", ignoreCase = true) ||
                            it.model.contains(newText ?: "", ignoreCase = true)
                }.toMutableList()

                currentIndex = 0
                updateUI()
                return true
            }
        })

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            if (CarRepository.displayCars.isNotEmpty()) {
                currentIndex = (currentIndex + 1) % CarRepository.displayCars.size
                updateUI()
            }
        }

        findViewById<Button>(R.id.btnRentInitial).setOnClickListener {
            if (CarRepository.displayCars.isNotEmpty()) {
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("CAR_DATA", CarRepository.displayCars[currentIndex])
                }
                startActivity(intent)
            }
        }

        updateUI()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("SAVED_INDEX", currentIndex)
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun updateUI() {
        val tvBalance = findViewById<TextView>(R.id.tvCreditBalance)
        tvBalance.text = "Credits: ${CarRepository.userCredits}"

        if (CarRepository.displayCars.isEmpty()) {
            findViewById<TextView>(R.id.tvCarName).text = "No cars available"
            findViewById<Button>(R.id.btnRentInitial).isEnabled = false
            findViewById<ImageView>(R.id.ivCar).setImageResource(0)
            return
        }

        if (currentIndex >= CarRepository.displayCars.size) {
            currentIndex = 0
        }

        val car = CarRepository.displayCars[currentIndex]
        findViewById<TextView>(R.id.tvCarName).text = "${car.name} ${car.model}"
        findViewById<ImageView>(R.id.ivCar).setImageResource(car.imageResId)
        findViewById<RatingBar>(R.id.rbCarRating).rating = car.rating
        findViewById<Button>(R.id.btnRentInitial).isEnabled = true
    }
}