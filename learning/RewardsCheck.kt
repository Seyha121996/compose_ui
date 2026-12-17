package com.example.mycomposeapp.practice

fun main() {
    val initial = Rewards()
    check(initial.redeem() == initial)
    check(!Rewards(49).canRedeem)
    check(Rewards(49).redeem().points == 49)
    val earned = (1..5).fold(initial) { state, _ -> state.earn() }
    check(initial.points == 0)
    check(earned.canRedeem && earned.points == 50)
    check(earned.redeem() == initial)
    check(Rewards(70).redeem().points == 20)
    check(runCatching { Rewards(-1) }.isFailure)
    println("Rewards checks passed")
}
