package com.example.hw1

import android.content.Context

class AppPreferences(context: Context) {

    private val preferences = context.applicationContext.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE
    )

    var onboardingCompleted: Boolean
        get() = preferences.getBoolean(KEY_ONBOARDING_COMPLETED, false)
        set(value) {
            preferences.edit()
                .putBoolean(KEY_ONBOARDING_COMPLETED, value)
                .apply()
        }

    var sortType: SortType
        get() = SortType.entries.firstOrNull {
            it.name == preferences.getString(KEY_SORT_TYPE, null)
        } ?: SortType.ALPHABET
        set(value) {
            preferences.edit()
                .putString(KEY_SORT_TYPE, value.name)
                .apply()
        }

    private companion object {
        const val PREFERENCES_NAME = "app_preferences"
        const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        const val KEY_SORT_TYPE = "sort_type"
    }
}
