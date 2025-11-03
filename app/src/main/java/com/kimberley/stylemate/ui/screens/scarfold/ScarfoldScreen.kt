package com.kimberley.stylemate.ui.screens.scarfold

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.kimberley.stylemate.navigation.ROUT_HOME
//import com.kimberley.stylemate.navigation.ROUT_INTENT
import com.kimberley.stylemate.ui.theme.SageGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldScreen(navController: NavController){

    //Scaffold

    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        //TopBar
        topBar = {
            TopAppBar(
                title = { Text("Scaffold Screen") },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back/nav */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SageGreen,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "shopping cart",
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "info",
                        )
                    }
                }
            )

        },



        //BottomBar
        bottomBar = {
            NavigationBar(
                containerColor = SageGreen
            ){
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0
                        navController.navigate(ROUT_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0
                        navController.navigate(ROUT_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0
                        //  navController.navigate(ROUT_HOME)
                    }
                )

            }
        },

        //FloatingActionButton
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Add action */ },
                containerColor = SageGreen,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },

        //Contents
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                //.background(color = Color.White)
            ) {

                //Main contents
                Text(
                    text = "Mobile Phone Collection",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally),
                    color = SageGreen,

                    )
                Spacer(modifier = Modifier.height(height = 10.dp))

                //Card

                Card(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(height = 180.dp).padding(10.dp),
                    //colors = CardDefaults.cardColors(SageGreen)
                    elevation = CardDefaults.cardElevation(5.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(5.dp)
                    ) {
                        Image(
                            painter = painterResource(id = com.kimberley.stylemate.R.drawable.ic_hanger),
                            contentDescription = "samsung",
                            modifier = Modifier.size(180.dp).clip(shape = RoundedCornerShape(10.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(text = "Phone", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Brand : Samsung S25", fontSize = 15.sp)
                            Text(text = "size : 6.8 inch", fontSize = 15.sp)
                            Text(text = "Colour : Green", fontSize = 15.sp)
                            Text(text = "Ksh.120000", fontSize = 15.sp, color = SageGreen)
                            Row {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                            }
                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(size = 10.dp),
                                colors = ButtonDefaults.buttonColors(SageGreen),

                                ) {
                                Text(text = "Add to Cart")

                            }
                        }

                    }

                }

                //End of Card
                Spacer(modifier = Modifier.height(height = 10.dp))

                //Card

                Card(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(height = 180.dp).padding(10.dp),
                    //colors = CardDefaults.cardColors(SageGreen)
                    elevation = CardDefaults.cardElevation(5.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(5.dp)
                    ) {
                        Image(
                            painter = painterResource(id = com.kimberley.stylemate.R.drawable.ic_hanger),
                            contentDescription = "samsung",
                            modifier = Modifier.size(180.dp).clip(shape = RoundedCornerShape(10.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(text = "Phone", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Brand : Samsung A56", fontSize = 15.sp)
                            Text(text = "size : 6.7 inch", fontSize = 15.sp)
                            Text(text = "Colour : Grey", fontSize = 15.sp)
                            Text(text = "Ksh.60000", fontSize = 15.sp, color = SageGreen)
                            Row {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                            }
                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(size = 10.dp),
                                colors = ButtonDefaults.buttonColors(SageGreen),

                                ) {
                                Text(text = "Add to Cart")

                            }
                        }

                    }

                }

                //End Of Card
                Spacer(modifier = Modifier.height(height = 10.dp))
                //Card

                Card(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(height = 180.dp).padding(10.dp),
                    //colors = CardDefaults.cardColors(SageGreen)
                    elevation = CardDefaults.cardElevation(5.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(5.dp)
                    ) {
                        Image(
                            painter = painterResource(id = com.kimberley.stylemate.R.drawable.ic_hanger),
                            contentDescription = "Iphone",
                            modifier = Modifier.size(180.dp).clip(shape = RoundedCornerShape(10.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(text = "Phone", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Brand : iPhone 15", fontSize = 15.sp)
                            Text(text = "size : 6.1 inch", fontSize = 15.sp)
                            Text(text = "Colour : Dark Green", fontSize = 15.sp)
                            Text(text = "Ksh.100000", fontSize = 15.sp, color = SageGreen)
                            Row {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "star",
                                    tint = SageGreen
                                )
                            }
                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(size = 10.dp),
                                colors = ButtonDefaults.buttonColors(SageGreen),

                                ) {
                                Text(text = "Add to Cart")

                            }
                        }

                    }

                }


            }


        }

    )

    //End of scaffold

}


@Composable
@Preview(showBackground = true)
fun ScaffoldScreenPreview(){
    ScaffoldScreen(rememberNavController())
}