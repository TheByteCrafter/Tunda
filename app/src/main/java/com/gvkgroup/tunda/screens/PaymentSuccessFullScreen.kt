package com.gvkgroup.tunda.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gvkgroup.tunda.ui.theme.CreamOrange

@Composable
fun PaymentSuccessFullScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize().background(CreamOrange)
            .padding(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.Center
    ) {
        item{
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.CheckCircle,
                    modifier=Modifier.size(100.dp),
                    contentDescription = null, tint = Color.White)
            }
        }

        item{
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Delivered Successfully", textAlign = TextAlign.Center,
                    fontSize = 24.sp,
                    color = Color.White
                )
                Text("Dropped Off at your location at 6:30AM",
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    color = Color.White)
            }

        }
        item{
            Spacer(modifier = Modifier.size(12.dp))
        }

        item{
            Card(
                modifier=Modifier.fillMaxWidth(),
                colors= CardDefaults.cardColors(containerColor = Color.White)
            ){
                Column(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Text("Settlement Channel", color=Color.Black)
                        Text("MPESA", fontWeight = FontWeight.Bold, color=Color.Black)



                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Column(){
                            Text("- Aromatic Pishori Rice", color=Color.Black, fontWeight = FontWeight.Bold)
                            Text("  5KG Milled Harvest . MweaBasin", fontSize = 12.sp,color=Color.Black)
                        }

                        Text("KSh 1,400", fontWeight = FontWeight.Bold, color=Color.Black)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Column(){
                            Text("- Hass Ovacados", color=Color.Black, fontWeight = FontWeight.Bold)
                            Text("  2KG Crate . KipkarenHighlands", fontSize = 12.sp,color=Color.Black)
                        }

                        Text("KSh 1,400", fontWeight = FontWeight.Bold, color=Color.Black)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().background(Color.Gray.copy(0.2f)).padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Text("Settlement Channel", color=Color.Black)
                        Text("MPESA", fontWeight = FontWeight.Bold, color=Color.Black)



                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().background(Color.Gray.copy(0.2f)).padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Column(){
                            Text("TOTAL DISCHARGED", color=Color.Black, fontWeight = FontWeight.Bold)
                            Text("Tax and cold chain included", fontSize = 12.sp,color=Color.Black)
                        }

                        Text("KSh 1,720", fontWeight = FontWeight.Bold,fontSize = 28.sp, color=Color.Black)
                    }

                }

            }
        }

        item{
            Spacer(modifier = Modifier.size(12.dp))
        }

        item{
            Card(
                modifier=Modifier.fillMaxWidth(),
                colors= CardDefaults.cardColors(containerColor = Color.White)
            ){
                Column(
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween){
                        Text("Direct fragment payout", color=Color.Black, fontWeight = FontWeight.Bold)
                        Text("KSh 1,460", fontWeight = FontWeight.Bold, color=CreamOrange)
                    }

                    Text("85% of this settlement disbursed straight to Mwea & Kipkraken  growers within 6 minutes of arrival conformation",
                        color=Color.Black.copy(0.8f))
                    LinearProgressIndicator(
                        progress = {0.75f},
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = CreamOrange,
                        trackColor = Color.Gray.copy(0.2f),
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                        gapSize = (-8).dp,
                        drawStopIndicator = {}

                    )
                }
            }
        }

        item{
            Spacer(modifier=Modifier.height(20.dp))
            Button(onClick = {},
                shape= RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor =CreamOrange
                ),
                modifier = Modifier.fillMaxWidth().height(50.dp),) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Icon(Icons.Default.Download, contentDescription = "")
                    Text("View Digital Receipts")
                }
            }

            Spacer(modifier=Modifier.height(10.dp))

            Button(onClick = {
                onBackClick()
            },
                shape= RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor =Color.Black
                ),
                modifier = Modifier.fillMaxWidth().height(50.dp),) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text("Back to home")
                    Spacer(modifier=Modifier.width(10.dp))
                    Icon(Icons.Default.ArrowForwardIos, contentDescription = "")

                }
            }
        }

    }
    
}