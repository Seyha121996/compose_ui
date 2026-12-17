package com.example.mycomposeapp.practice

fun main() {
    val member = Member("Seyha", Rewards(70))
    val loading = WalletState.Loading
    check(loading.reduce(WalletEvent.Redeem) == loading)
    val failed = loading.reduce(WalletEvent.LoadFailed("Offline"))
    check(failed == WalletState.Failed("Offline"))
    check(failed.reduce(WalletEvent.Retry) == loading)
    val ready = loading.reduce(WalletEvent.Loaded(member))
    val after = ready.reduce(WalletEvent.Redeem)
    check(after == WalletState.Ready(Member("Seyha", Rewards(20))))
    check(member.rewards.points == 70)
    check(after.reduce(WalletEvent.Redeem) == after)
    check(after.reduce(WalletEvent.Loaded(member)) == after)
    println("Wallet checks passed")
}
