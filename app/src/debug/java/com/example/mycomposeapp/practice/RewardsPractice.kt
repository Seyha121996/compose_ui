package com.example.mycomposeapp.practice

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true, widthDp = 360)
@Composable
fun RewardsPractice() {
    var points by rememberSaveable { mutableIntStateOf(0) }
    val rewards = Rewards(points)
    MaterialTheme {
        RewardsCard(
            rewards = rewards,
            onEarn = { points = rewards.earn().points },
            onRedeem = { points = rewards.redeem().points }
        )
    }
}

@Composable
fun RewardsCard(rewards: Rewards, onEarn: () -> Unit, onRedeem: () -> Unit) {
    Card(Modifier.fillMaxWidth().padding(16.dp)) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Coffee rewards", style = MaterialTheme.typography.titleLarge)
            Text("${rewards.points} points", style = MaterialTheme.typography.headlineMedium)
            Text(if (rewards.canRedeem) "Your coffee is ready to claim."
                 else "${50 - rewards.points} more points for a coffee.")
            Button(onClick = onEarn, modifier = Modifier.fillMaxWidth()) {
                Text("Earn 10 points")
            }
            OutlinedButton(onClick = onRedeem, enabled = rewards.canRedeem,
                modifier = Modifier.fillMaxWidth()) {
                Text("Redeem 50 points")
            }
        }
    }
}
