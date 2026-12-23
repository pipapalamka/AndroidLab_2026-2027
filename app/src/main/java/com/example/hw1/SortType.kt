package com.example.hw1

enum class SortType {
    ALPHABET,
    ID,
    DATE
}

fun sortHeroes(heroes: List<HeroItem>, sortType: SortType): List<HeroItem> {
    return when (sortType) {
        SortType.ALPHABET -> heroes.sortedBy { it.name.lowercase() }
        SortType.ID -> heroes.sortedBy { it.id }
        SortType.DATE -> heroes.sortedByDescending { it.date }
    }
}
