
package com.example.movieapp.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileRole
import com.example.movieapp.ui.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    onSwitchProfile: () -> Unit,
    profileViewModel: ProfileViewModel = viewModel()
) {
    val profiles by profileViewModel.profiles.collectAsState()

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var selectedRole by remember {
        mutableStateOf(ProfileRole.BLUE)
    }
    var photoUri by remember { mutableStateOf<String?>(null) }
    var editingId by remember { mutableStateOf<Int?>(null) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->

        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) {
                // Persistent permission may not be available.
            }

            photoUri = uri.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedButton(
            onClick = onSwitchProfile,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Switch Profile")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (editingId == null) "Create Profile" else "Edit Profile",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Choose your background",
            style = MaterialTheme.typography.titleMedium
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            onClick = {
                selectedRole = ProfileRole.PURPLE
            },
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF2E1A4D)
            ),
            border = if (selectedRole == ProfileRole.PURPLE) {
                androidx.compose.foundation.BorderStroke(
                    2.dp,
                    Color(0xFFC59BFF)
                )
            } else null
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedRole == ProfileRole.PURPLE,
                    onClick = {
                        selectedRole = ProfileRole.PURPLE
                    }
                )

                Text(
                    text = "Purple",
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            onClick = {
                selectedRole = ProfileRole.BLUE
            },
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1B3152)
            ),
            border = if (selectedRole == ProfileRole.BLUE) {
                androidx.compose.foundation.BorderStroke(
                    2.dp,
                    Color(0xFF80B7FF)
                )
            } else null
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedRole == ProfileRole.BLUE,
                    onClick = {
                        selectedRole = ProfileRole.BLUE
                    }
                )

                Text(
                    text = "Blue",
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            if (photoUri != null) {
                AsyncImage(
                    model = photoUri,
                    contentDescription = "Profile photo",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    photoPicker.launch(arrayOf("image/*"))
                }
            ) {
                Text("Choose Photo")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (name.isNotBlank()) {
                    profileViewModel.saveProfile(
                        id = editingId,
                        name = name.trim(),
                        photoUri = photoUri,
                        role = selectedRole
                    )

                    name = ""
                    selectedRole = ProfileRole.BLUE
                    photoUri = null
                    editingId = null
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = name.isNotBlank()
        ) {
            Text(
                if (editingId == null) "Create Profile"
                else "Save Changes"
            )
        }

        if (editingId != null) {
            TextButton(
                onClick = {
                    name = ""
                    selectedRole = ProfileRole.BLUE
                    photoUri = null
                    editingId = null
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancel Editing")
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = "Saved Profiles",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = profiles,
                key = { it.id }
            ) { profile ->

                ProfileItem(
                    profile = profile,

                    onEdit = {
                        editingId = profile.id
                        name = profile.name
                        selectedRole = ProfileRole.normalize(profile.role)
                        photoUri = profile.photoUri
                    },

                    onDelete = {
                        profileViewModel.deleteProfile(profile)

                        if (editingId == profile.id) {
                            editingId = null
                            name = ""
                            selectedRole = ProfileRole.BLUE
                            photoUri = null
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ProfileItem(
    profile: Profile,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Row(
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
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = profile.name.take(1).uppercase(),
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = profile.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = ProfileRole.normalize(profile.role),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                TextButton(onClick = onEdit) {
                    Text("Edit")
                }

                TextButton(onClick = onDelete) {
                    Text("Delete")
                }
            }
        }
    }
}
