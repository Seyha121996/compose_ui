package com.example.mycomposeapp.practice

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// The preview owns state. In an app, the ViewModel can own it instead.
@Preview(showBackground = true, widthDp = 360)
@Composable
fun WalletLab() {
    var state by remember { mutableStateOf<WalletState>(WalletState.Loading) }
    fun send(event: WalletEvent) { state = state.reduce(event) }

    MaterialTheme {
        Column(Modifier.padding(16.dp)) {
            WalletScreen(state, ::send)
            HorizontalDivider(Modifier.padding(vertical = 16.dp))
            Text("Preview controls", style = MaterialTheme.typography.labelLarge)
            if (state == WalletState.Loading) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { send(WalletEvent.Loaded(Member("Seyha", Rewards(70)))) }) {
                        Text("Load 70 points")
                    }
                    OutlinedButton(onClick = { send(WalletEvent.LoadFailed("You’re offline.")) }) {
                        Text("Fail")
                    }
                }
            } else {
                TextButton(onClick = { state = WalletState.Loading }) { Text("Reset demo") }
            }
        }
    }
}

@Composable
fun WalletScreen(state: WalletState, onEvent: (WalletEvent) -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Coffee wallet", style = MaterialTheme.typography.titleLarge)
            when (state) {
                WalletState.Loading -> {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text("Loading your balance…")
                }
                is WalletState.Failed -> {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = { onEvent(WalletEvent.Retry) }) { Text("Retry") }
                }
                is WalletState.Ready -> {
                    val member = state.member
                    Text(member.name)
                    Text("${member.rewards.points} points", style = MaterialTheme.typography.headlineMedium)
                    Button(
                        enabled = member.rewards.canRedeem,
                        onClick = { onEvent(WalletEvent.Redeem) }
                    ) { Text("Redeem 50 points") }
                }
            }
        }
    }
}
