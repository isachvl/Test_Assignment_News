package com.example.test_assignment.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.test_assignment.R

@Composable
fun ErrorShow(ErrorText: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                imageVector = ImageVector.vectorResource(R.drawable.connection_error),
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )
            Text(
                text = ErrorText, fontSize = 20.sp, modifier = Modifier.padding(16.dp)
            )
        }

    }
}

@Composable
fun EmptyShow() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                imageVector = ImageVector.vectorResource(R.drawable.empty),
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )
            Text(
                text = stringResource(R.string.EmptyPublicate),
                fontSize = 20.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

    }
}

@Composable
fun LoadingShow() {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.loading)
    )
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LottieAnimation(
                composition = composition,
                iterations = LottieConstants.IterateForever,
                modifier = Modifier.size(200.dp)
            )
            Text(
                text = stringResource(R.string.loading),
                fontSize = 20.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

    }
}