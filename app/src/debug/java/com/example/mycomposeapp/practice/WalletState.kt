package com.example.mycomposeapp.practice

data class Member(val name: String, val rewards: Rewards)

sealed class WalletState {
    data object Loading : WalletState()
    data class Ready(val member: Member) : WalletState()
    data class Failed(val message: String) : WalletState()
}

sealed class WalletEvent {
    data class Loaded(val member: Member) : WalletEvent()
    data class LoadFailed(val message: String) : WalletEvent()
    data object Retry : WalletEvent()
    data object Redeem : WalletEvent()
}

// Only accept events that make sense for the current screen.
fun WalletState.reduce(event: WalletEvent): WalletState = when (event) {
    is WalletEvent.Loaded -> if (this is WalletState.Loading) WalletState.Ready(event.member) else this
    is WalletEvent.LoadFailed -> if (this is WalletState.Loading) WalletState.Failed(event.message) else this
    WalletEvent.Retry -> if (this is WalletState.Failed) WalletState.Loading else this
    WalletEvent.Redeem -> if (this is WalletState.Ready && member.rewards.canRedeem) {
        copy(member = member.copy(rewards = member.rewards.redeem()))
    } else this
}
