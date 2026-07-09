package com.demo.demoapicall.ui.screen

import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.visible
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.demo.demoapicall.R
import com.demo.demoapicall.ui.mvi.LoginEffect
import com.demo.demoapicall.ui.mvi.LoginIntent
import com.demo.demoapicall.viewmodle.LoginViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlin.math.log


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen() {

    val loginViewModel: LoginViewModel = hiltViewModel()
    val loginState = loginViewModel.loginState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        loginViewModel.loginEffect.collect { event->
            when(event){

                is LoginEffect.ShowToast->{
                    Toast.makeText(context,event.msg, Toast.LENGTH_LONG).show()
                }
            }
        }

    }


    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.splash_bg),
            "Splash Background",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.5f),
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
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(20.dp)
        ) {


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(color = Color.White).padding(10.dp)
            ) {
                OutlinedTextField(

                    loginState.value.email,
                    label ={ Text("Email")},
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
                    onValueChange = {
                        loginViewModel.processIntent(
                            LoginIntent.OnEmailChange(it)

                        )
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().
                    background(color = Color.White),
                )
                Spacer(Modifier.padding(10.dp))

                OutlinedTextField(
                    loginState.value.password,
                    label ={ Text("Password")},
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(mask = '*'),
                    onValueChange = {
                        loginViewModel.processIntent(
                            LoginIntent.OnPasswordChange(it)
                        )

                    },

                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().
                    background(color = Color.White),
                )

            }



            Spacer(Modifier.padding(20.dp))

            ElevatedButton(
                enabled = !loginState.value.isLoading,
                onClick = {
                    loginViewModel.processIntent(LoginIntent.LoginClick)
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


                ) { Text("Login") }

            Spacer(Modifier.padding(20.dp))

            LinearProgressIndicator(

                modifier = Modifier
                    .fillMaxWidth()
                    .visible(loginState.value.isLoading),
                color = Color.Blue,
                trackColor = Color.White.copy(alpha = 0.7f)
            )

        }


        Spacer(Modifier.padding(20.dp))

        loginState.value.loginResponse?.let {
            Toast.makeText(context,it.token, Toast.LENGTH_LONG).show()
        }



    }

}