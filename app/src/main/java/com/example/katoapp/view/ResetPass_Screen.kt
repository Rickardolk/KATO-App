package com.example.katoapp.view

import android.app.Activity
import android.content.Context
import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.Alignment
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
import com.example.katoapp.viewModel.AuthenticationViewModel

@Composable
fun ResetPass_Screen(
    modifier: Modifier = Modifier,
    context: Context,
    navController: NavController,
    authViewModel: AuthenticationViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }

    BackHandler {
        navController.popBackStack()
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
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Lets Join with US" ,
                fontSize = 32.sp ,
                fontWeight = FontWeight.Medium ,
                color = Color.White ,
                textAlign = TextAlign.Center ,
                modifier = Modifier
                    .fillMaxWidth()
            )

            Text(
                text = "Create your account" ,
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
                value = email ,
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

            Spacer(modifier.height(8.dp))
            Button(
                onClick = { authViewModel.resetPass(email,  context, navController)},
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.button_color)
                )
            ) {
                Text(
                    text = "Reset Password" ,
                    fontSize = 14.sp ,
                    fontWeight = FontWeight.Bold ,
                    color = Color.White
                )
            }

            Spacer(modifier.height(16.dp))
            Row(
                modifier
                    .fillMaxWidth() ,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                TextButton(
                    onClick = { navController.navigate("Login_Screen")},
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                ) {
                    Text(
                        text = "Kembali" ,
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