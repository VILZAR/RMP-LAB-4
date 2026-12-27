package com.example.affirmations.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

// Оба ресурса заданы числами. По аннотациям Android Studio заметит, если их перепутать.
data class Affirmation(
    @param:StringRes val stringResourceId: Int,
    @param:DrawableRes val imageResourceId: Int
)
