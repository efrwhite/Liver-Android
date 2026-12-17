
package com.example.liver.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ExpectationsGreen = Color(0xFF11745F)
private val ExpectationsOrange = Color(0xFFE15B2D)
private val ExpectationsCream = Color(0xFFFFF9EF)
private val ExpectationsRed = Color(0xFFE78B8B)
private val ExpectationsBorderGreen = Color(0xFF68B5A0)

@Composable
fun ExpectationsScreen(
    onNextClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ExpectationsCream
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = WindowInsets.navigationBars.asPaddingValues()
        ) {

            // Green header
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(165.dp)
                        .statusBarsPadding(),
                    color = ExpectationsGreen
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "Once you are medically cleared, here is what to expect, from scheduling your surgery through long-term recovery.",
                            color = Color.White,
                            fontSize = 18.sp,
                            lineHeight = 23.sp
                        )
                    }
                }
            }

            // Timeline and information cards
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 18.dp,
                            vertical = 22.dp
                        )
                ) {

                    // Timeline steps
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "OR Date",
                            "In the OR",
                            "Waking up",
                            "Discharge"
                        ).forEach { step ->

                            Surface(
                                color = Color.White,
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(
                                    1.dp,
                                    Color.LightGray
                                )
                            ) {
                                Text(
                                    text = step,
                                    fontSize = 14.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier.padding(
                                        horizontal = 15.dp,
                                        vertical = 16.dp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Information cards
                    ExpectationCard(
                        title = "In the operating room",
                        description = "Surgery typically runs 4–6 hours, timed closely with the recipient's procedure. Robotic Technique is used when appropriate to minimize incisions.",
                        borderColor = ExpectationsRed
                    )

                    ExpectationCard(
                        title = "Waking up & early recovery",
                        description = "Pain is managed with medication and typically improves day by day. Most donors are walking within 24 hours and go home in 5–7 days.",
                        borderColor = ExpectationsBorderGreen
                    )

                    ExpectationCard(
                        title = "How is the recipient doing?",
                        description = "Your coordinator can share general updates on the recipient's recovery, within the limits of their privacy.",
                        borderColor = ExpectationsRed
                    )

                    ExpectationCard(
                        title = "Long-term outlook",
                        description = "Your liver regrows to near-full size within a few months. Most donors return to full activity, with periodic follow-up visits.",
                        borderColor = ExpectationsBorderGreen
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Next button
                    Button(
                        onClick = onNextClick,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .height(54.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ExpectationsOrange
                        ),
                        shape = RoundedCornerShape(30.dp),
                        contentPadding = PaddingValues(
                            horizontal = 26.dp,
                            vertical = 12.dp
                        )
                    ) {
                        Text(
                            text = "Next: Privacy and confidentiality",
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun ExpectationCard(
    title: String,
    description: String,
    borderColor: Color
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        color = Color.White,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = 17.dp,
                vertical = 16.dp
            )
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                color = Color.DarkGray
            )
        }
    }
}
