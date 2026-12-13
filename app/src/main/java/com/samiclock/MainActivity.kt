
package com.samiclock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SamiClockApp()
        }
    }
}

@Composable
fun SamiClockApp() {
    val blue = Color(0xFF4776E6)
    var coaching by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7FC))
            .padding(20.dp)
    ) {
        Text(
            "SAMI CLOCK",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = blue
        )

        Text("Your Daily Life Companion", color = Color.Gray)

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(Color.White)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("Assalamu Alaikum ❤️", fontSize = 21.sp)
                Spacer(Modifier.height(12.dp))

                Text(
                    SimpleDateFormat("hh:mm a", Locale.getDefault())
                        .format(Date()),
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = blue
                )

                Text(
                    SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault())
                        .format(Date()),
                    color = Color.Gray
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Text("Today's Routine", fontSize = 21.sp,
            fontWeight = FontWeight.Bold)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Coaching Today")
            Spacer(Modifier.weight(1f))
            Switch(
                checked = coaching,
                onCheckedChange = { coaching = it }
            )
        }

        Text(
            if (coaching) "Coaching Mode ON"
            else "No Coaching Mode ON",
            color = blue
        )

        Spacer(Modifier.height(15.dp))

        Text("Your Daily Tasks", fontSize = 21.sp,
            fontWeight = FontWeight.Bold)

        listOf(
            "🕌 Prayer Times",
            "📚 Japanese N5 Study",
            "🔥 NoFap Tracker",
            "⏰ Daily Routine",
            "💪 Motivation"
        ).forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                colors = CardDefaults.cardColors(Color.White)
            ) {
                Text(item, modifier = Modifier.padding(18.dp),
                    fontSize = 17.sp)
            }
        }
    }
}
