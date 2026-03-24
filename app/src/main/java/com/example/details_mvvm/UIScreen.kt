package com.example.details_mvvm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ScreenUI(viewModel: PostViewModel = viewModel()){

    val posts by viewModel.posts1.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column() {
            Top()
            Middle(posts)
        }
        Bottom()
    }
}

@Composable
fun Top(){
    Row(modifier = Modifier.fillMaxWidth().padding(24.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically)
    {
        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "")

        Row(Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text("Details",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun Middle(posts : List<Posts1>){

    Column(modifier = Modifier.fillMaxSize()
        .padding(24.dp))
    {
        Text("ID : $2",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0XFF0D47A1)
        )

        Spacer(Modifier.height(10.dp))

        Text("Introduction to Design",
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = Color.Black
        )

        Spacer(Modifier.height(10.dp))

        Text("A brief overview of core design principles and workflows.",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
    }
}

@Composable
fun Bottom(){

    Row(modifier = Modifier
        .fillMaxSize(),
        verticalAlignment = Alignment.Bottom) {

        Row(
            modifier = Modifier.fillMaxWidth()
                .background(Color.White)
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        )
        {
            Icon(imageVector = Icons.Default.Home, contentDescription = "",
                modifier = Modifier.size(30.dp),
                tint = Color(0XFF0D47A1))
            Icon(imageVector = Icons.Default.AccountBox, contentDescription = "",
                modifier = Modifier.size(30.dp),
                tint = Color.Gray)
            Icon(imageVector = Icons.Default.Person, contentDescription = "",
                tint = Color.Gray)
        }
    }

}