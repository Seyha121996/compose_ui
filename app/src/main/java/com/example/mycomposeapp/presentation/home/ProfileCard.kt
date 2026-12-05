package com.example.mycomposeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mycomposeapp.presentation.theme.MyComposeAppTheme

/** Your ProfileCard from Lessons 1 and 2, now shown after login. */
@Composable
fun ProfileCard(
    name: String,
    city: String,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "$name ($city)", style = MaterialTheme.typography.headlineSmall)
        Text(
            text = "Flutter Developer → Learning Kotlin",
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(Modifier.height(8.dp))
        Row {
            Text(
                text = "Logout",
                color = Color.White,
                modifier = Modifier
                    .padding(8.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(Color.Red)
                    .clickable(onClick = onLogoutClick)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileCardPreview() {
    MyComposeAppTheme {
        ProfileCard(name = "Sam", city = "PP", onLogoutClick = {})
    }
}
