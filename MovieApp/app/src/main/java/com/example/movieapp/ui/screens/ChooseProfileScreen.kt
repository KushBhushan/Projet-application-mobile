
package com.example.movieapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileRole
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import coil.compose.AsyncImage

@Composable
fun ChooseProfileScreen(
    profiles: List<Profile>,
    onProfileSelected: (Profile) -> Unit,
    onCreateProfileClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Welcome to CineScope",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Who is watching?",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 12.dp, bottom = 24.dp)
        )

        if (profiles.isEmpty()) {
            Text(
                text = "You don't have any profiles yet.",
                style = MaterialTheme.typography.bodyLarge
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(profiles, key = { it.id }) { profile ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onProfileSelected(profile) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (
                                ProfileRole.normalize(profile.role) == ProfileRole.PURPLE
                            ) {
                                Color(0xFF2E1A4D)
                            } else {
                                Color(0xFF1B3152)
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (profile.photoUri != null) {
                                AsyncImage(
                                    model = profile.photoUri,
                                    contentDescription = profile.name,
                                    modifier = Modifier
                                        .size(65.dp)
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Surface(
                                    modifier = Modifier.size(65.dp),
                                    shape = CircleShape,
                                    color = if (
                                        ProfileRole.normalize(profile.role) == ProfileRole.PURPLE
                                    ) {
                                        Color(0xFF673AB7)
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer
                                    }
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = profile.name.firstOrNull()?.uppercase() ?: "?",
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {
                                Text(
                                    text = profile.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )

                                Text(
                                    text = if (
                                        ProfileRole.normalize(profile.role) == ProfileRole.PURPLE
                                    ) "Purple" else "Blue",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = onCreateProfileClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Create Profile")
        }
    }
}
