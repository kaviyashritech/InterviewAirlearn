package com.example.interviewairlearn

import android.app.Notification
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.interviewairlearn.ui.theme.Home
import com.example.interviewairlearn.ui.theme.InterviewAirlearnTheme
import com.example.interviewairlearn.ui.theme.Screen
import com.example.interviewairlearn.ui.theme.Search
import com.example.interviewairlearn.ui.theme.Settings
import kotlinx.coroutines.flow.MutableStateFlow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InterviewAirlearnTheme {
                myBottomNavBar()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun myBottomNavBar() {


    val context = LocalContext.current.applicationContext
    val navigationController =  rememberNavController()
    val selected = remember {
        mutableStateOf(Icons.Default.Home)
    }



    TopAppBar(title = {
        Text(text = "kaviya")
    }, navigationIcon = {
        IconButton(onClick = { Toast.makeText(context,"whatsapp", Toast.LENGTH_SHORT).show()

        }) {
            Icon(painter = painterResource(R.drawable.ic_launcher_background), contentDescription = "navigation logo")
        }
    }, actions = {
        IconButton(onClick = {
            Toast.makeText(context,"first icon", Toast.LENGTH_SHORT).show()
        }) {
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = "1st icon")
        }


        IconButton(onClick = {
            Toast.makeText(context,"second icon", Toast.LENGTH_SHORT).show()
        }) {
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = "2nd icon")
        }

        IconButton(onClick = {
            Toast.makeText(context,"third icon", Toast.LENGTH_SHORT).show()
        }) {
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = "3rd icon")
        }



    }, colors = TopAppBarDefaults.topAppBarColors(titleContentColor = Color.White, navigationIconContentColor = Color.White, containerColor = Color.Green)
    )





//    Scaffold(bottomBar = {
//        BottomAppBar(
//            containerColor = Color.Green
//        ) {
//            IconButton(onClick = {
//                selected.value = Icons.Default.Home
//                navigationController.navigate(Screen.home.screen){
//                   popUpTo(0)
//                }
//            }, modifier = Modifier.weight(1f)) {
//                Icon(Icons.Default.Home, contentDescription = "home screen",
//                    tint = if(selected == Icons.Default.Home) Color.White else Color.Gray)
//            }
//
//
//            IconButton(onClick = {
//                selected.value = Icons.Default.Search
//                navigationController.navigate(Screen.search.screen){
//                    popUpTo(0)
//                }
//            }, modifier = Modifier.weight(1f)) {
//                Icon(Icons.Default.Search, contentDescription = "search screen",
//                    tint = if(selected == Icons.Default.Search) Color.White else Color.Gray)
//            }
//
//
//            IconButton(onClick = {
//                selected.value = Icons.Default.Settings
//                navigationController.navigate(Screen.settings.screen){
//                    popUpTo(0)
//                }
//            }, modifier = Modifier.weight(1f)) {
//                Icon(Icons.Default.Settings, contentDescription = "settings screen",
//                    tint = if(selected == Icons.Default.Settings) Color.White else Color.Gray)
//            }
//
//
//            IconButton(onClick = {
//                selected.value = Icons.Default.Notifications
//                navigationController.navigate(Screen.notifications.screen){
//                    popUpTo(0)
//                }
//            }, modifier = Modifier.weight(1f)) {
//                Icon(Icons.Default.Notifications, contentDescription = "notification screen",
//                    tint = if(selected == Icons.Default.Notifications) Color.White else Color.Gray)
//            }
//
//
//        }
//    }) {paddingValues ->
//        NavHost(navController = navigationController, startDestination = Screen.home.screen, modifier = Modifier.padding(paddingValues)){
//            composable (Screen.home.screen){ Home() }
//            composable (Screen.settings.screen){ Settings() }
//            composable (Screen.search.screen){ Search() }
//            composable (Screen.notifications.screen){ Notification() }
//        }
//
//    }



}








@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InterviewAirlearnTheme {
        myBottomNavBar()
    }
}