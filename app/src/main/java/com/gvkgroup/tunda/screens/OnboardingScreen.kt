package com.gvkgroup.tunda.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowRightAlt
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.ArrowRightAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gvkgroup.tunda.R
import com.gvkgroup.tunda.ui.theme.CreamOrange


@Composable
fun OnBoardingScreen(
    modifier: Modifier = Modifier,
    onExploreFreshHarvest:()-> Unit
){
    Column(
        modifier=Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(painter= painterResource(id= R.drawable.logo_light), contentDescription = "")
        Spacer(modifier=Modifier.height(16.dp))
        Row(
            modifier=Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text("Direct farm harvest for every kitchen & kitchen partner",
                fontSize = 24.sp, lineHeight = 28.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
        }

        Row(
            modifier=Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(".Pure",color = Color.Gray)
            Spacer(modifier=Modifier.padding(4.dp))
            Text(".Direct",color = Color.Gray)

            Spacer(modifier=Modifier.padding(4.dp))
            Text(".Grounded",color = Color.Gray)
        }

        Spacer(modifier=Modifier.padding(24.dp))
        Button(
            shape = RoundedCornerShape(10.dp),
            onClick = {
                onExploreFreshHarvest()
            },
            modifier = Modifier.fillMaxWidth().padding(8.dp).height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CreamOrange
            )
        ){
            Row(
                modifier=Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text("Explore fresh harvest", fontSize = 16.sp, lineHeight = 18.sp,)
                Icon(Icons.AutoMirrored.Filled.ArrowRightAlt,contentDescription = "")
            }

        }
        Spacer(modifier=Modifier.padding(8.dp))
        Row(
            modifier=Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(Icons.Filled.Agriculture,contentDescription = "",tint= Color.Gray)
            Spacer(modifier=Modifier.padding(4.dp))
            Text("Kyoto and Regional Growers", color = Color.Gray)


        }

    }

    
}