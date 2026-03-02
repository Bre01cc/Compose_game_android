package com.aphamogged.exerciciotela

import android.R.attr.contentDescription
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aphamogged.exerciciotela.ui.theme.ExercicioTelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercicioTelaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            GamerPoint(modifier = Modifier.padding(innerPadding), color = Color.Green)
                }
            }
        }
    }
}

@Composable
fun GamerPoint(
    modifier: Modifier = Modifier,
    color: Color
)
{

    Column(
        modifier = modifier
            .background(Color.Black)
            .fillMaxSize()
            .padding(vertical = 50.dp),
        Arrangement.SpaceBetween

    ) {
        Column() {
            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween

                ,

                ) {
                Row() {
                    Text(
                        text = "SCORE:0050",
                        color = Color.White,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "LIVES:",
                        color = Color.White,
                        modifier = Modifier,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold

                    )
                    Image(
                        modifier = Modifier
                            .size(8.dp),
                        painter = painterResource(R.drawable.ic_android_black_24dp),
                        contentDescription = "Android enemy",


                        )
                    Image(
                        modifier = Modifier
                            .size(8.dp),
                        painter = painterResource(R.drawable.ic_android_black_24dp),
                        contentDescription = "Android enemy",


                        )
                    Image(
                        modifier = Modifier
                            .size(8.dp),
                        painter = painterResource(R.drawable.ic_android_black_24dp),
                        contentDescription = "Android enemy",


                        )
                }

            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                Arrangement.Center
            ) {
                Image(
                    modifier = Modifier
                        .size(60.dp),
                    painter = painterResource(R.drawable.ic_android_black_24dp),
                    colorFilter = ColorFilter.tint(Color(76, 175, 80, 255)),
                    contentDescription = "Android enemy"



                )
                Image(
                    modifier = Modifier
                        .size(60.dp),
                    painter = painterResource(R.drawable.ic_android_black_24dp),
                    colorFilter = ColorFilter.tint(Color(215, 18, 80, 255)),
                    contentDescription = "Android enemy"


                )
                Image(
                    modifier = Modifier
                        .size(60.dp),
                    painter = painterResource(R.drawable.ic_android_black_24dp),
                    colorFilter = ColorFilter.tint(Color(30, 57, 233, 255)),
                    contentDescription = "Android enemy",


                    )
                Image(
                    modifier = Modifier
                        .size(60.dp),
                    painter = painterResource(R.drawable.ic_android_black_24dp),
                    colorFilter = ColorFilter.tint(Color(185, 201, 36, 255)),
                    contentDescription = "Android enemy",


                    )
                Image(
                    modifier = Modifier
                        .size(60.dp),
                    painter = painterResource(R.drawable.ic_android_black_24dp),
                    colorFilter = ColorFilter.tint(Color(152, 234, 17, 255)),
                    contentDescription = "Android enemy"

                )
            }
        }
        StarGame(modifier= Modifier)
        
    }

}

@Composable
fun StarGame(modifier: Modifier = Modifier) {
    Column(
        modifier  = Modifier,
        Arrangement.Center,
        Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .size(60.dp),
            painter = painterResource(R.drawable.ic_android_black_24dp),
            colorFilter = ColorFilter.tint(Color(152, 234, 17, 255)),
            contentDescription = "Android enemy"

        )
        Column(
            modifier = Modifier.background(Color(111,122,122))
                .fillMaxWidth()
                .height(35.dp),
            Arrangement.Center,
            Alignment.CenterHorizontally,

        ) {
            Text(
                text = "PRESS START",
                color = Color.White,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold
                )
        }
    }
}

