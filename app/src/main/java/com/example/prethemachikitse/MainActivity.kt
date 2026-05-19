package com.example.pratham_chikitse

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        setContent {
            EmergencyGuideApp(
                onSpeak = { text ->
                    tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            )
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.ENGLISH
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}

@Composable
fun EmergencyGuideApp(onSpeak: (String) -> Unit) {

    val context = LocalContext.current

    var selectedEmergency by remember {
        mutableStateOf("Snake Bite")
    }

    val emergencyData = mapOf(

        "Snake Bite" to listOf(
            "Keep the patient calm",
            "Do not suck venom",
            "Immobilize the affected area",
            "Take patient to hospital immediately"
        ),

        "Burn" to listOf(
            "Cool the burn under running water",
            "Do not apply toothpaste or oil",
            "Cover with clean cloth",
            "Seek medical attention"
        ),

        "Heart Attack" to listOf(
            "Call emergency services",
            "Help patient sit calmly",
            "Loosen tight clothes",
            "Monitor breathing"
        ),

        "Fracture" to listOf(
            "Do not move injured area",
            "Use support or splint",
            "Apply ice pack",
            "Visit nearest hospital"
        ),

        "Choking" to listOf(
            "Encourage coughing",
            "Give back blows",
            "Perform abdominal thrusts",
            "Call emergency help"
        )
    )

    val hospitals = listOf(
        "District Emergency Hospital",
        "City Trauma Care Center",
        "Red Cross Emergency Unit"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFF5F5),
                        Color(0xFFFFEAEA)
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🚑 Pratham Chikitse",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFB00020)
        )

        Text(
            text = "AI Emergency First Aid Guide",
            fontSize = 18.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Emergency Tiles",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        emergencyData.keys.forEach { emergency ->

            Button(
                onClick = {
                    selectedEmergency = emergency
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F)
                ),

                shape = RoundedCornerShape(14.dp)
            ) {

                Text(
                    emergency,
                    fontSize = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            shape = RoundedCornerShape(20.dp),

            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = selectedEmergency,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFB00020)
                )

                Spacer(modifier = Modifier.height(15.dp))

                emergencyData[selectedEmergency]?.forEachIndexed { index, step ->

                    Text(
                        text = "${index + 1}. $step",
                        fontSize = 18.sp,
                        modifier = Modifier.padding(vertical = 5.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        val speechText =
                            emergencyData[selectedEmergency]?.joinToString(". ")

                        if (speechText != null) {
                            onSpeak(speechText)
                        }

                        Toast.makeText(
                            context,
                            "Audio Instructions Started",
                            Toast.LENGTH_SHORT
                        ).show()
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00796B)
                    ),

                    shape = RoundedCornerShape(12.dp)
                ) {

                    Icon(
                        Icons.Default.VolumeUp,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        "Audio Mode",
                        fontSize = 18.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Nearest Emergency Centers",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        hospitals.forEach { hospital ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),

                elevation = CardDefaults.cardElevation(5.dp),

                shape = RoundedCornerShape(14.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        Icons.Default.LocalHospital,
                        contentDescription = null,
                        tint = Color.Red
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        hospital,
                        fontSize = 17.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}