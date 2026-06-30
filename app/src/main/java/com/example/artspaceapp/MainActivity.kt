package com.example.artspaceapp

import android.graphics.Paint
import android.os.Bundle
import android.text.style.BackgroundColorSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.intellij.lang.annotations.JdkConstants


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Artapp(

                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Artapp(modifier: Modifier = Modifier){
    val count = remember { mutableStateOf(1) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ArtImage(count = count)
        Spacer(modifier = Modifier.height(16.dp))
        Arttext(count = count)
        Row(modifier = Modifier) {
            ArtSwtich(
                count = count
            )
        }
    }
}
@Composable
fun ArtImage(count : MutableState<Int> , modifier: Modifier = Modifier) {
    val imageres = when(count.value){
        1 -> R.drawable.tajmahal
        2 -> R.drawable.india_gate
        3 -> R.drawable.qutub_minar
        else -> R.drawable.tajmahal
    }

    Box(
        modifier = Modifier.size(350.dp)
            .padding(33.dp)

    ) {
        Image(
            painter = painterResource(imageres),
            contentDescription = "Taj Mahal",
            modifier = Modifier.fillMaxSize()

        )
    }
}
@Composable
fun Arttext(count : MutableState<Int>, modifier: Modifier = Modifier){
    val Textres = when(count.value){
        1 -> "Taj Mahal\n" + "BABAR" + "(1968)"
        2 -> "India Gate\n" + "Britishers" + "(1998)"
        3 -> "Qutub Minar\n" + "Aurangzeb" + "(1962)"
        else -> "Taj Mahal\n" + "BABAR" + "(1968)"
    }
    Text(text = Textres,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.background(color = Color.LightGray)
            .padding(16.dp))
}

@Composable
fun ArtSwtich(count: MutableState<Int>, modifier: Modifier = Modifier.padding(16.dp)){

    Button(onClick =
        {if (count.value> 1) count.value--
        }, modifier = Modifier.padding(16.dp)) { Text(text = "Previous")}

    Button(onClick =
        {count.value++
        }, modifier = Modifier.padding(16.dp)) { Text(text = "Next") }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceAppTheme {
    }
}