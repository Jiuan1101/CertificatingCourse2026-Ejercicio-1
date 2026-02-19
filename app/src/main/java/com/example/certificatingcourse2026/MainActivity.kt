package com.example.certificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificatingcourse2026.ui.theme.CertificatingCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Renggli Juarez Ian Phillippe",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, modifier: Modifier = Modifier) {

    Row(
        modifier = modifier
            .fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top

    ) {
        Image(
            painter = painterResource(
                id = R.drawable.logofi
            ),
            contentDescription = null,
            alpha = 0.4F,
            modifier = modifier
                .size(200.dp)



            )
        Image(
            painter = painterResource(
                id = R.drawable.logounam
            ),
            contentDescription = null,
            alpha = 0.4F,
            modifier = modifier
                .size(200.dp)




            )

    }

    Column(
        modifier = modifier
        .fillMaxSize()
        .padding(all = 50.dp),
        verticalArrangement = Arrangement.Center
    ) {


        Box(
            contentAlignment = Alignment.Center
        ){
        Image(
            painter = painterResource(
                id = R.drawable.android_download_free_png
            ),
            contentDescription = null,
            alpha = 0.4F,
            modifier = modifier,



        )

        Text(
            text = name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        }

        Text(
            text = "Ha completado de manera exitosa dos horas de curso Android",
            fontSize = 20.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
    Row(
        modifier = modifier
            .fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom

    ) {
        Image(
            painter = painterResource(
                id = R.drawable.firma1
            ),
            contentDescription = null,
            alpha = 0.4F,
            modifier = modifier
                .size(200.dp)
                .padding(all = 10.dp)



        )
        Image(
            painter = painterResource(
                id = R.drawable.firma2
            ),
            contentDescription = null,
            alpha = 0.4F,
            modifier = modifier
                .size(200.dp)
                .padding(all = 10.dp)




        )

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CertificatingCourse2026Theme {
        CertificatingCourse("Renggli Juarez Ian Phillippe")
    }
}