package com.example.liver.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.liver.R

private val MapGreen = Color(0xFF11745F)
private val MapOrange = Color(0xFFE15B2D)
private val MapCream = Color(0xFFFFF9EF)

@Composable
fun MapScreen(
    onCallTeamClick: () -> Unit = {},
    onMessageClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MapCream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {

            // Green header
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(75.dp),
                color = MapGreen
            ) {}

            // Main screen content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp)
            ) {

                Spacer(modifier = Modifier.height(65.dp))

                // Map image
                Image(
                    painter = painterResource(
                        id = R.drawable.hume_lee_map
                    ),
                    contentDescription = "Map showing Hume-Lee Transplant Center",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Information card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MapGreen
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(
                            horizontal = 20.dp,
                            vertical = 24.dp
                        )
                    ) {

                        Text(
                            text = "Hume-Lee Transplant Center",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "VCU Health’s Hume-Lee Transplant Center is a leading transplant center with a rich history dating back to 1957, known for its innovative research, expert medical team, excellent patient care, and 569 organ transplants performed in 2025.",
                            fontSize = 17.sp,
                            lineHeight = 23.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }

            // Bottom buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 32.dp,
                        vertical = 22.dp
                    ),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Button(
                    onClick = onCallTeamClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(58.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MapOrange
                    )
                ) {
                    Text(
                        text = "Call team",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                OutlinedButton(
                    onClick = onMessageClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(58.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.5.dp,
                        MapGreen
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White
                    )
                ) {
                    Text(
                        text = "Message",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF174D2B)
                    )
                }
            }
        }
    }
}
