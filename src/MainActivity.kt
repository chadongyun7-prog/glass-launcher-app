package com.example.glasslauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GlassLauncherScreen()
        }
    }
}

@Composable
fun GlassLauncherScreen() {
    var isLiquidGlass by remember { mutableStateOf(false) }

    val cardCornerRadius by animateDpAsState(
        targetValue = if (isLiquidGlass) 32.dp else 20.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "corner"
    )

    val cardBgColor by animateColorAsState(
        targetValue = if (isLiquidGlass) Color.White.copy(alpha = 0.14f) else Color(0xFF252B36),
        label = "bgColor"
    )

    val rimLightBrush = if (isLiquidGlass) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.85f),
                Color.White.copy(alpha = 0.20f),
                Color(0xFF7DD3FC).copy(alpha = 0.55f),
                Color(0xFFF472B6).copy(alpha = 0.45f)
            ),
            start = Offset(0f, 0f),
            end = Offset(400f, 400f)
        )
    } else {
        Brush.linearGradient(listOf(Color.Transparent, Color.Transparent))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isLiquidGlass) Color(0xFF060913) else Color(0xFF12151C))
    ) {
        if (isLiquidGlass) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(65.dp)
            ) {
                drawCircle(
                    color = Color(0xFF0088FF),
                    radius = 380f,
                    center = Offset(size.width * 0.15f, size.height * 0.22f)
                )
                drawCircle(
                    color = Color(0xFFFF2A5F),
                    radius = 340f,
                    center = Offset(size.width * 0.85f, size.height * 0.45f)
                )
                drawCircle(
                    color = Color(0xFF00D2FF),
                    radius = 400f,
                    center = Offset(size.width * 0.35f, size.height * 0.82f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(cardCornerRadius))
                    .background(cardBgColor)
                    .border(1.5.dp, rimLightBrush, RoundedCornerShape(cardCornerRadius))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = if (isLiquidGlass) "Liquid Glass 모드" else "One UI 모드",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = if (isLiquidGlass) "고투명 굴절 & 광원 림 라이트" else "실용적인 갤럭시 기본 홈 감성",
                        color = Color.White.copy(alpha = 0.75f),
                        fontSize = 12.sp
                    )
                }
                Switch(
                    checked = isLiquidGlass,
                    onCheckedChange = { isLiquidGlass = it }
                )
            }

            val sampleApps = listOf("전화", "메시지", "삼성 월렛", "통화 녹음", "카메라", "갤러리", "굿락", "설정")
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(vertical = 24.dp)
            ) {
                items(sampleApps.size) { index ->
                    val interactionSource = remember { MutableInteractionSource() }
                    val isPressed by interactionSource.collectIsPressedAsState()

                    val bubbleScale by animateFloatAsState(
                        targetValue = if (isPressed) 1.16f else 1.0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioLowBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        ),
                        label = "bubbleScale"
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.scale(bubbleScale)
                    ) {
                        val iconShape = if (isLiquidGlass) CircleShape else RoundedCornerShape(22.dp)
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(iconShape)
                                .background(cardBgColor)
                                .border(1.5.dp, rimLightBrush, iconShape)
                                .clickable(
                                    interactionSource = interactionSource,
                                    indication = null
                                ) {
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = sampleApps[index].take(1),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = sampleApps[index],
                            color = Color.White,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(cardCornerRadius))
                    .background(cardBgColor)
                    .border(1.5.dp, rimLightBrush, RoundedCornerShape(cardCornerRadius))
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("전화", "인터넷", "카메라", "앱스").forEach { dockItem ->
                    Text(
                        text = dockItem,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
