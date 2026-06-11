package com.example.saludoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProfileApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileApp() {
    var darkMode by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme() else lightColorScheme()
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mi Perfil") },
                    actions = {
                        TextButton(onClick = { }) {
                            Text("Editar")
                        }
                    }
                )
            },
            floatingActionButtonPosition = FabPosition.End,

            floatingActionButton = {
                FloatingActionButton(
                    onClick = { },
                    modifier = Modifier.padding(bottom = 70.dp)
                ) {
                    Text("📷", fontSize = 24.sp)
                }
            }
        ) { paddingValues ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    AvatarSection()
                    Spacer(modifier = Modifier.height(20.dp))
                }

                item {
                    InfoCard(
                        title = "Datos personales",
                        content = "Nombre: Adrian Salazar\nCarrera: Programación Mobile"
                    )
                }

                item {
                    InfoCard(
                        title = "Contacto",
                        content = "Email: adrian@email.com\nTeléfono: +56 9 1234 5678"
                    )
                }

                item {
                    SkillsCard()
                }

                item {
                    DarkModeCard(
                        darkMode = darkMode,
                        onDarkModeChange = { darkMode = it }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(180.dp))
                }
            }
        }
    }
}

@Composable
fun AvatarSection() {
    var avatarPresionado by remember { mutableStateOf(false) }

    val colorAvatar by animateColorAsState(
        targetValue = if (avatarPresionado)
            Color(0xFF4CAF50)
        else
            MaterialTheme.colorScheme.primary,
        label = "colorAvatar"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(colorAvatar)
                .clickable {
                    avatarPresionado = !avatarPresionado
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AS",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Adrian Salazar",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Estudiante de programación",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun InfoCard(title: String, content: String) {
    var visible by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            TextButton(
                onClick = { visible = !visible }
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Text(
                    text = content,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkillsCard() {
    var visible by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            TextButton(
                onClick = { visible = !visible }
            ) {
                Text(
                    text = "Habilidades",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AssistChip(
                            onClick = { },
                            label = { Text("Kotlin") }
                        )

                        AssistChip(
                            onClick = { },
                            label = { Text("Compose") }
                        )

                        AssistChip(
                            onClick = { },
                            label = { Text("Material 3") }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Proyectos: 3")
                    Text("Commits: 24")
                }
            }
        }
    }
}

@Composable
fun DarkModeCard(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Modo oscuro",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Switch(
                checked = darkMode,
                onCheckedChange = onDarkModeChange
            )
        }
    }
}