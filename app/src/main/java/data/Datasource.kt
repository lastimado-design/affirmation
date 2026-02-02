package com.example.affirmationcard.data

import com.example.affirmationcard.R
import com.example.affirmationcard.models.Affirmation

class Datasource {
    fun loadAffirmations(): List<Affirmation> {
        return listOf(
            Affirmation(R.string.affirmation1, R.drawable.a1),
            Affirmation(R.string.affirmation2, R.drawable.a2),
            Affirmation(R.string.affirmation3, R.drawable.a3),
            Affirmation(R.string.affirmation4, R.drawable.a4),
            Affirmation(R.string.affirmation5, R.drawable.a5),
            Affirmation(R.string.affirmation6, R.drawable.a6),
            Affirmation(R.string.affirmation7, R.drawable.a7),
            Affirmation(R.string.affirmation8, R.drawable.a8),
            Affirmation(R.string.affirmation9, R.drawable.a9),
            Affirmation(R.string.affirmation10, R.drawable.a10)
        )
    }
}
