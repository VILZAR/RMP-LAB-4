package com.example.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @param:StringRes val name: Int,
    val availableCourses: Int,
    @param:DrawableRes val image: Int
)
