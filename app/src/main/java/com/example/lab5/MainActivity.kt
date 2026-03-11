package com.example.woof

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.woof.R

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WoofApp()
        }
    }
}

data class Dog(
    val name: String,
    val age: String,
    val image: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WoofApp() {

    val dogs = listOf(
        Dog("Koda","2 years old", R.drawable.dog1),
        Dog("Lola","16 years old", R.drawable.dog2),
        Dog("Frankie","2 years old", R.drawable.dog3),
        Dog("Nox","8 years old", R.drawable.dog4),
        Dog("Faye","8 years old", R.drawable.dog5),
        Dog("Bella","14 years old", R.drawable.dog6),
        Dog("Moana","2 years old", R.drawable.dog7),
        Dog("Tzeitel","7 years old", R.drawable.dog8)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Woof") }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(10.dp)
        ) {

            items(dogs) { dog ->
                DogItem(dog)
            }

        }
    }
}

@Composable
fun DogItem(dog: Dog) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column(
            modifier = Modifier
                .clickable { expanded = !expanded }
                .padding(12.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = dog.image),
                    contentDescription = dog.name,
                    modifier = Modifier.size(60.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = dog.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = dog.age,
                        fontSize = 14.sp
                    )
                }

                Icon(
                    imageVector = Icons.Filled.ExpandMore,
                    contentDescription = "expand"
                )
            }

            if (expanded) {

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Friendly dog that loves playing and walking.",
                    fontSize = 14.sp
                )
            }
        }
    }
}