package com.example.interviewairlearn.ui.theme

sealed class Screen(val screen :String){
    data object home : Screen("Home")
    data object settings : Screen("settings")
    data object search : Screen("search")
    data object notifications : Screen("notifications")

}