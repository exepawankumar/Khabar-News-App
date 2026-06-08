package com.example.khabarapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.example.khabarapp.R

data class Page(
    val title: String,
    val description: String,
    @DrawableRes
    val image: Int
)

val pages = listOf(
    Page(
        title = "\uD83D\uDCF0 Stay Ahead of Every Story",
        description = "Get breaking news, trending headlines, and important updates from trusted sources around the world—all in one place.",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "\uD83C\uDFAF News That Matches Your Interests",
        description = "Explore technology, business, sports, entertainment, health, and more. Discover stories that matter to you.",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "\uD83D\uDD14 Instant Breaking News Alerts",
        description = "Enable notifications to receive important updates, trending stories, and breaking news as they happen.",
        image = R.drawable.onboarding3
    )
)