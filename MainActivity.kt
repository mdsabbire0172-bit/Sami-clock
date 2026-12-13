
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
    val bg = Color(0xFFF4F7FC)
    val blue = Color(0xFF4776E6)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(20.dp)
        ) {
            Text(
                "SAMI CLOCK",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = blue
            )

            Text(
                "Your daily life companion",
                color = Color.Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Assalamu Alaikum ❤️", fontSize = 21.sp)
                    Text("Stay focused. Build your future.",
                        color = Color.Gray)
                    Spacer(modifier = Modifier.height(15.dp))
                    Text("Today's Progress", color = blue)
                    Text("Keep moving forward!",
                        fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            DashboardCard("🕌 Prayer Times", "Five daily prayer reminders")
            DashboardCard("📚 Japanese N5", "Study and improve every day")
            DashboardCard("⏰ Daily Routine", "Coaching / No Coaching")
            DashboardCard("🔥 NoFap Tracker", "Your personal progress")
            DashboardCard("💪 Motivation", "Stay strong and focused")
        }
    }
}

@Composable
fun DashboardCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 18.sp,
                fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color.Gray,
                fontSize = 13.sp)
        }
    }
}
