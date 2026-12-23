package com.example.hw1

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class HeroItem(
    val id: Int,
    val name: String,
    val date: Date
)

fun loadSampleHeroes(context: Context): List<HeroItem> {
    val names = context.resources.getStringArray(R.array.hero_names)
    val dates = context.resources.getStringArray(R.array.hero_dates)
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    return names.indices.map { index ->
        HeroItem(
            id = index + 1,
            name = names[index],
            date = dateFormat.parse(dates[index]) ?: Date(0L)
        )
    }
}
