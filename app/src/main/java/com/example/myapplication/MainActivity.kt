package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                BusinessCard()
            }
        }
    }
}


@Composable
fun BusinessCard() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F6FA)),
        contentAlignment = Alignment.Center
    ) {


        Card(
            modifier = Modifier
                .fillMaxWidth(0.90f)
                .padding(16.dp),
            shape = RoundedCornerShape(32.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 18.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                // Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 32.dp,
                                topEnd = 32.dp
                            )
                        )
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF771C1B),
                                    Color(0xFFC65F59)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {


                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "NK",
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF771C1B)
                        )
                    }
                }



                Spacer(
                    modifier = Modifier.height(30.dp)
                )


                Text(
                    text = "Nozomi Claude Kawakami",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF771C1B)
                )



                Spacer(
                    modifier = Modifier.height(8.dp)
                )


                Text(
                    text = "Bachelor of Science in Information Technology",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color(0xFF771C1B)
                )


                Text(
                    text = "3rd Year Student",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF771C1B)
                )



                Spacer(
                    modifier = Modifier.height(30.dp)
                )



                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 45.dp),
                    color = Color.LightGray
                )



                Spacer(
                    modifier = Modifier.height(25.dp)
                )



                // Contact Information
                ContactItem(
                    icon = Icons.Default.Phone,
                    label = "+63 969 464 9679"
                )


                ContactItem(
                    icon = Icons.Default.Email,
                    label = "nckawakami50332@liceo.edu.ph"
                )



                Spacer(
                    modifier = Modifier.height(30.dp)
                )



                // Minimal Sky Blue Footer
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(Color(0xFFE1F5FE))
                        .padding(
                            horizontal = 35.dp,
                            vertical = 12.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "IT Student • Developer • Learner",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF0288D1)
                    )

                }

            }
        }
    }
}




@Composable
fun ContactItem(
    icon: ImageVector,
    label: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 45.dp,
                vertical = 8.dp
            )
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFFFCE8E6))
            .padding(
                horizontal = 18.dp,
                vertical = 14.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {


        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
                .background(Color(0xFF771C1B)),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )

        }



        Spacer(
            modifier = Modifier.width(18.dp)
        )



        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF771C1B)
        )

    }
}



@Preview(
    showBackground = true,
    widthDp = 360
)
@Composable
fun BusinessCardPreview() {

    MyApplicationTheme {
        BusinessCard()
    }

}