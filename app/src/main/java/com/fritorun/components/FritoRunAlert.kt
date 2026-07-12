package com.fritorun.components

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.fritorun.ui.theme.*

@Composable
fun FritoRunAlertDialog(
    visible: Boolean,
    icon: ImageVector,
    iconTint: Color,
    title: String,
    message: String,
    confirmText: String,
    confirmColor: Color = TigerOrange,
    onConfirm: () -> Unit,
    dismissText: String? = null,
    dismissColor: Color = MediumGray,
    onDismiss: (() -> Unit)? = null
) {
    AnimatedVisibility(
        visible = visible,
        enter = scaleIn(
            animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)
        ) + fadeIn(),
        exit = scaleOut() + fadeOut()
    ) {
        Dialog(
            onDismissRequest = { onDismiss?.invoke() },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(iconTint.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(40.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = message,
                        fontSize = 15.sp,
                        color = DarkGray,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    if (dismissText != null && onDismiss != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = LightGray,
                                    contentColor = DarkGray
                                ),
                                border = null
                            ) {
                                Text(
                                    text = dismissText,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp
                                )
                            }

                            Button(
                                onClick = onConfirm,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = confirmColor
                                )
                            ) {
                                Text(
                                    text = confirmText,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp,
                                    color = White
                                )
                            }
                        }
                    } else {
                        Button(
                            onClick = onConfirm,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = confirmColor
                            )
                        ) {
                            Text(
                                text = confirmText,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                color = White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SuccessAlert(
    visible: Boolean,
    message: String = "¡Contraseña cambiada con éxito!",
    onConfirm: () -> Unit
) {
    FritoRunAlertDialog(
        visible = visible,
        icon = Icons.Filled.Check,
        iconTint = DustyGrape,
        title = "Éxito",
        message = message,
        confirmText = "Aceptar",
        confirmColor = TigerOrange,
        onConfirm = onConfirm
    )
}

@Composable
fun ConfirmationAlert(
    visible: Boolean,
    message: String = "¿Seguro que desea cancelar?",
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    FritoRunAlertDialog(
        visible = visible,
        icon = Icons.Filled.Warning,
        iconTint = WarningRed,
        title = "Confirmación",
        message = message,
        confirmText = "No, continuar",
        confirmColor = TigerOrange,
        onConfirm = onConfirm,
        dismissText = "Sí, cancelar",
        dismissColor = MediumGray,
        onDismiss = onDismiss
    )
}
