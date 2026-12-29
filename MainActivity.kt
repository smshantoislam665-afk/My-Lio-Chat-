package com.liochat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF6C3CE9)
private val DeepPurple = Color(0xFF241044)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LioChatHome() }
    }
}

@Composable
fun LioChatHome() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().background(Color(0xFFF7F3FF))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().background(DeepPurple).padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("LIO", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.width(8.dp))
                Text("CHAT", color = Color(0xFFD8C7FF), fontSize = 27.sp, fontWeight = FontWeight.Light)
            }
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("স্বাগতম LIO CHAT-এ", color = DeepPurple, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                Text("তোমার ব্যক্তিগত চ্যাট অ্যাপ", color = Color.DarkGray, fontSize = 16.sp)
                Spacer(Modifier.height(24.dp))
                Surface(color = Purple, shape = RoundedCornerShape(16.dp)) {
                    Text(
                        "প্রাথমিক অ্যাপ স্ক্রিন",
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp),
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.height(18.dp))
                Text(
                    "ফোন নম্বর লগইন, ক্লাউড চ্যাট ও মিডিয়া ফিচার পরবর্তী ধাপে যুক্ত হবে।",
                    color = Color.Gray,
                    fontSize = 13.sp
                )
            }
        }
    }
}
