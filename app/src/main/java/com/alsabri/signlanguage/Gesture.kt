package com.alsabri.signlanguage

data class Gesture(
    val name: String,   // название жеста (например "Привет")
    val imageResId: Int,  // ссылка на картинку
    val description: String  // описание жеста
)