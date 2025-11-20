package com.example.woof_app

import androidx.annotation.DrawableRes

data class Dog(
    val name: String,
    val age: Int,
    @DrawableRes val imageRes: Int,
    val description: String
)

val dogList = listOf(
    Dog("Koda", 2, R.drawable.koda, "Koda is a sweet and playful dog."),
    Dog("Lola", 16, R.drawable.lola, "Lola loves snacks and long naps."),
    Dog("Frankie", 7, R.drawable.frankie, "Frankie enjoys running around the park."),
    Dog("Nox", 8, R.drawable.nox, "Nox is strong and protective."),
    Dog("Koda", 2, R.drawable.koda, "Koda is a sweet and playful dog."),
    Dog("Lola", 16, R.drawable.lola, "Lola loves snacks and long naps."),
    Dog("Frankie", 7, R.drawable.cho, "Frankie enjoys running around the park."),
    Dog("Nox", 8, R.drawable.nox, "Nox is strong and protective."),
    Dog("Koda", 2, R.drawable.koda, "Koda is a sweet and playful dog."),
    Dog("Lola", 16, R.drawable.lola, "Lola loves snacks and long naps."),
    Dog("Frankie", 7, R.drawable.frankie, "Frankie enjoys running around the park."),
    Dog("Nox", 8, R.drawable.nox, "Nox is strong and protective."),
)
