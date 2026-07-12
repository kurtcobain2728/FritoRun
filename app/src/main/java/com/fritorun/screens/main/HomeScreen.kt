package com.fritorun.screens.main

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fritorun.data.MockAuthProvider
import com.fritorun.ui.theme.*

@Composable
fun HomeScreen() {
    val user = MockAuthProvider.currentUser
    val isDriver = user?.isDriver ?: false
    var isJornadaActiva by remember { mutableStateOf(false) }

    val buttonColor by animateColorAsState(
        targetValue = if (isJornadaActiva) DustyGrape else TigerOrange,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 300f),
        label = "buttonColor"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isDriver) "¡Bienvenido, Taxista!" else "¡Bienvenido, ${user?.name ?: "Usuario"}!",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Black,
            textAlign = TextAlign.Center
        )

        if (isDriver) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isJornadaActiva) "Jornada Activa" else "Jornada Inactiva",
                fontSize = 16.sp,
                color = if (isJornadaActiva) DustyGrape else MediumGray,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .size(200.dp)
                    .shadow(12.dp, CircleShape)
                    .clip(CircleShape)
                    .background(buttonColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { isJornadaActiva = !isJornadaActiva },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.PowerSettingsNew,
                        contentDescription = "Toggle Jornada",
                        tint = White,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isJornadaActiva) "Detener\nJornada" else "Iniciar\nJornada",
                        color = White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))
        } else {
            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LightGray)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "¿A dónde vamos hoy?",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = DarkGray
                    )
                }
            }
        }
    }
}
