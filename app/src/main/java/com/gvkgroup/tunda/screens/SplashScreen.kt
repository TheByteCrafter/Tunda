package com.gvkgroup.tunda.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.gvkgroup.tunda.R
import com.gvkgroup.tunda.ui.theme.CreamOrange
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onSplashSpinned:()-> Unit)
{

    LaunchedEffect(Unit) {

        //wait 3 seconds then we go to the next screen
        delay(3000.milliseconds)
        //call this method so tha we tell nav graph to navigate to the otjer scren
        onSplashSpinned()
    }
    Column(
        modifier=Modifier.fillMaxSize().background(CreamOrange),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(painter= painterResource(id=R.drawable.logo),contentDescription=null)


    }
}