package com.example.katoapp.view.splashScreen

import android.app.Activity
import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.katoapp.MainActivity
import com.example.katoapp.R
import kotlinx.coroutines.delay

@Composable
fun Splash_Screen() {
    val context = LocalContext.current
    var startActivity by remember { mutableStateOf(false) }

    val alphaAnim = animateFloatAsState(
        targetValue = if (startActivity) 1f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = ""
    )

    LaunchedEffect(key1 = true) {
        startActivity = true
        delay(3000)
        context.startActivity(Intent(context, MainActivity::class.java))
        (context as? Activity)?.finish()
    }

    Splash(alpha = alphaAnim.value)
}

@Composable
fun Splash(
    modifier: Modifier = Modifier,
    alpha : Float
) {
    Box(
        modifier
            .fillMaxSize()
            .background(colorResource(R.color.dark_purple)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logo_kato),
            contentDescription = "logo_kato",
            modifier = Modifier
                .size(160.dp)
                .alpha(alpha)
        )
    }
}