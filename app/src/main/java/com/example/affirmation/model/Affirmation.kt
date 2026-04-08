package com.example.affirmation.model
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
class affirmation {

    data class Affirmation(
        @StringRes val stringResourceId: Int,
        @DrawableRes val imageResourceId: Int
    ) {
        val stringResId: Int
            get() {
                TODO()
            }
        val imageResId: Int
            get() {
                TODO()
            }
    }
}




