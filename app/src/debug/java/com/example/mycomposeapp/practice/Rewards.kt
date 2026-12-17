package com.example.mycomposeapp.practice

data class Rewards(val points: Int = 0) {
    init { require(points >= 0) }

    val canRedeem: Boolean get() = points >= 50

    fun earn(): Rewards = copy(points = points + 10)

    fun redeem(): Rewards =
        if (canRedeem) copy(points = points - 50) else this
}
