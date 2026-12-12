package com.guildlauncher.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Dark Red & Netherite Palette
object GuildThemeColors {
    val NetheriteBg = Color(0xFF120D0E)
    val NetheriteSurface = Color(0xFF1B1315)
    val NetheriteCard = Color(0xFF24181B)
    val CrimsonPrimary = Color(0xFFD32F2F)
    val CrimsonAccent = Color(0xFFFF5252)
    val TextPrimary = Color(0xFFF7ECEE)
    val TextSecondary = Color(0xFFB8A1A6)
    val BorderDark = Color(0xFF3A2529)
}

@Composable
fun GuildHomeScreen(
    selectedVersion: String = "1.21.4 Fabric",
    accountName: String = "Player",
    onPlayClick: () -> Unit = {},
    onDownloadsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    var selectedNav by remember { mutableStateOf("Home") }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(GuildThemeColors.NetheriteBg)
    ) {
        // Left Navigation Menu (replaces top bar)
        Column(
            modifier = Modifier
                .width(210.dp)
                .fillMaxHeight()
                .background(GuildThemeColors.NetheriteSurface)
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "GUILD",
                    color = GuildThemeColors.CrimsonAccent,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                )

                val menuItems = listOf(
                    Triple("Home", Icons.Rounded.Home, {}),
                    Triple("Downloads", Icons.Rounded.Download, onDownloadsClick),
                    Triple("Settings", Icons.Rounded.Settings, onSettingsClick)
                )

                menuItems.forEach { (label, icon, action) ->
                    val active = selectedNav == label
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) GuildThemeColors.CrimsonPrimary.copy(alpha = 0.22f) else Color.Transparent,
                        border = if (active) BorderStroke(1.dp, GuildThemeColors.CrimsonAccent.copy(alpha = 0.5f)) else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedNav = label
                                action()
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = label,
                                tint = if (active) GuildThemeColors.CrimsonAccent else GuildThemeColors.TextSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = label,
                                color = if (active) GuildThemeColors.TextPrimary else GuildThemeColors.TextSecondary,
                                fontSize = 14.sp,
                                fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            // Account Box at bottom of menu
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = GuildThemeColors.NetheriteCard,
                border = BorderStroke(1.dp, GuildThemeColors.BorderDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(GuildThemeColors.CrimsonPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = accountName,
                        color = GuildThemeColors.TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // Main Content Area + Bottom PLAY Bar
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Welcome / Status Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = GuildThemeColors.NetheriteCard,
                border = BorderStroke(1.dp, GuildThemeColors.BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Welcome back",
                        color = GuildThemeColors.TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Netherite & Crimson UI active • Mods, modpacks, resource packs & shaders ready",
                        color = GuildThemeColors.TextSecondary,
                        fontSize = 13.sp
                    )
                }
            }

            // Bottom PLAY Bar
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = GuildThemeColors.NetheriteSurface,
                border = BorderStroke(1.dp, GuildThemeColors.BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Selected version",
                            color = GuildThemeColors.TextSecondary,
                            fontSize = 11.sp
                        )
                        Text(
                            text = selectedVersion,
                            color = GuildThemeColors.TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Button(
                        onClick = onPlayClick,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GuildThemeColors.CrimsonPrimary,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 28.dp, vertical = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "PLAY",
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }
        }
    }
}
