package com.example.thirtyday.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Task(
    @StringRes val day: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    @DrawableRes val image: Int
)
