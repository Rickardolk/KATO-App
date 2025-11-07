package com.example.katoapp.view

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.katoapp.R
import com.example.katoapp.data.GoogleAuthClient
import com.example.katoapp.viewModel.AuthenticationViewModel
import android.app.Activity
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import com.google.android.gms.auth.api.signin.GoogleSignIn

@Composable
fun Login_Screen(
    modifier: Modifier = Modifier,
    context: Context,
    navController: NavController,
    authViewModel: AuthenticationViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val googleAuthClient = remember { GoogleAuthClient(context) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.result
            val idToken = account.idToken
            if (idToken != null) {
                authViewModel.loginWithGoogle(idToken, context, navController)
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Gagal login: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    BackHandler {
        (context as? Activity)?.finish()
    }

    Box(
        modifier
            .fillMaxSize()
            .background(colorResource(R.color.dark_purple))
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome Back" ,
                fontSize = 32.sp ,
                fontWeight = FontWeight.Medium ,
                color = Color.White ,
                textAlign = TextAlign.Center ,
                modifier = Modifier
                    .fillMaxWidth()
            )

            Text(
                text = "Login to your account" ,
                fontSize = 16.sp ,
                fontWeight = FontWeight.Medium ,
                color = Color.White ,
                textAlign = TextAlign.Center ,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier.height(72.dp))
            OutlinedTextField(
                value = email,
                onValueChange = {email = it} ,
                shape = RoundedCornerShape(10.dp) ,
                label = { Text("Email") } ,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email ,
                        contentDescription = "icon_email"
                    )
                } ,
                singleLine = true ,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next
                ) ,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White ,
                    focusedLeadingIconColor = Color.White ,
                    focusedLabelColor = Color.White,
                    focusedTextColor = Color.White ,
                    unfocusedTextColor = colorResource(R.color.font_color) ,
                    cursorColor = Color.White
                ) ,
                modifier = Modifier
                    .fillMaxWidth()
            )

            Spacer(modifier.height(16.dp))
            OutlinedTextField(
                value = password ,
                onValueChange = {password = it} ,
                shape = RoundedCornerShape(10.dp) ,
                label = { Text("Password") } ,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock ,
                        contentDescription = "icon_password"
                    )
                } ,
                singleLine = true ,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ) ,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White ,
                    focusedLeadingIconColor = Color.White ,
                    focusedLabelColor = Color.White,
                    focusedTextColor = Color.White ,
                    unfocusedTextColor = colorResource(R.color.font_color) ,
                    cursorColor = Color.White
                ) ,
                modifier = Modifier
                    .fillMaxWidth()
            )

            Row(
                modifier
                    .fillMaxWidth(),
            ) {
                TextButton(
                    onClick = { navController.navigate("ResetPass_Screen")},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Text(
                        text = "Forgot Password?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier.height(16.dp))
            Button(
                onClick = {
                    authViewModel.login(email , password , context , navController)
                },
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.button_color)
                )
            ) {
                Text(
                    text = "Login" ,
                    fontSize = 14.sp ,
                    fontWeight = FontWeight.Bold ,
                    color = Color.White
                )
            }

            Spacer(modifier.height(16.dp))
            Row(
                modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    color = Color.White,
                    modifier = Modifier
                        .width(1.dp)
                        .weight(1f)
                )

                Text(
                    text = "Atau",
                    fontSize = 14.sp,
                    color = Color.White,
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                )

                HorizontalDivider(
                    color = Color.White,
                    modifier = Modifier
                        .width(1.dp)
                        .weight(1f)
                )

            }

            Spacer(modifier.height(12.dp))
            Text(
                text = "Masuk dengan",
                fontSize = 14.sp,
                color = Color.White
            )

            Spacer(modifier.height(8.dp))
            Button(
                onClick = {
                    val signInIntent = googleAuthClient.googleSignInClient.signInIntent
                    launcher.launch(signInIntent)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues(2.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_google),
                    contentDescription = "ic_google",
                    modifier = Modifier
                        .size(32.dp)
                )
            }

            Spacer(modifier.height(60.dp))
            Row(
                modifier
                    .fillMaxWidth() ,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Don't have an account?" ,
                    fontSize = 14.sp ,
                    fontWeight = FontWeight.Medium ,
                    color = Color.White
                )

                TextButton(
                    onClick = {navController.navigate("Register_Screen")},
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                ) {
                    Text(
                        text = "Register" ,
                        fontSize = 14.sp ,
                        fontWeight = FontWeight.Medium ,
                        color = Color.White,
                        textDecoration = TextDecoration.Underline
                    )
                }
            }


        }
    }

}

//@Preview
//@Composable
//private fun View() {
//
//}