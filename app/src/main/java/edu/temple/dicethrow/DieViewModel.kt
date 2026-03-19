package edu.temple.dicethrow

import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel: ViewModel() {
    var dieSides: Int = 6
    var currentRoll: Int = 1

    fun rollDie(): Int {
        currentRoll = Random.nextInt(1, dieSides + 1)
        return currentRoll
    }
}