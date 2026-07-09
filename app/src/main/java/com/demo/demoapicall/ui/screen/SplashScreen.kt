package com.demo.demoapicall.ui.screen

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.visible
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demo.demoapicall.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SplashPreview() {
    SplashScreen({})
}

@Composable
fun SplashScreen(moveToLogin: () -> Unit) {
    val handler = remember { Handler(Looper.getMainLooper()) }

    val scope = rememberCoroutineScope()

    val isEnabled= remember { mutableStateOf(true) }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.splash_bg),
            "Splash Background",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize(),
        )


        Text(
            "Aspen",
            style = TextStyle(color = Color.White, fontSize = 100.sp),
            fontFamily = FontFamily(Font(R.font.hiatus)),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(50.dp),
        )



        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
        ) {
            Text(
                "Plan your", style = TextStyle(
                    color = Color.White, fontSize = 30.sp,
                    fontWeight = FontWeight.Light
                ),
                fontFamily = FontFamily.SansSerif
            )
            Spacer(Modifier.padding(5.dp))
            Text(
                "Luxurious\nVacation", style = TextStyle(
                    color = Color.White, fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                ),
                fontFamily = FontFamily.Monospace
            )

            Spacer(Modifier.padding(20.dp))

            ElevatedButton(
                enabled = isEnabled.value,
                onClick = {

                    isEnabled.value=false
                    scope.launch(Dispatchers.Main) {
                        handler.postDelayed({ moveToLogin() }, 1500)
                    }

                },
                colors = ButtonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = Color.DarkGray,
                ),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp),
                contentPadding = PaddingValues(15.dp),


                ) { Text("Explore") }

            Spacer(Modifier.padding(20.dp))

            LinearProgressIndicator(

                modifier = Modifier.fillMaxWidth().visible(!isEnabled.value),
                color= Color.Blue, trackColor = Color.White.copy(alpha = 0.7f))

        }

    }
}