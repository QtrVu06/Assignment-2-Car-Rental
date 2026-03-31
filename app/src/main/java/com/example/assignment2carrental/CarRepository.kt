package com.example.assignment2carrental

object CarRepository {
    var userCredits = 500

    val availableCars = mutableListOf(
        Car(1, "Toyota", "Camry", 2022, 4.5f, 15000, 50, R.drawable.car1),
        Car(2, "Honda", "Civic", 2021, 4.0f, 20000, 45, R.drawable.car2),
        Car(3, "Tesla", "Model 3", 2023, 5.0f, 5000, 150, R.drawable.car3),
        Car(4, "Ford", "Mustang", 2020, 4.2f, 30000, 120, R.drawable.car4),
        Car(5, "Hyundai", "Tucson", 2025, 4.6f, 12000, 60, R.drawable.car5)
    )

    var displayCars = availableCars.toMutableList()

    fun updateAfterRental(carId: Int, totalCost: Int) {
        userCredits -= totalCost
        availableCars.removeIf { it.id == carId }
        displayCars = availableCars.toMutableList()
    }
}