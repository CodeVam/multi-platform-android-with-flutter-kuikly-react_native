package com.balanzhang.myapp.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.balanzhang.myapp.lib.LocalNavigator
import com.balanzhang.myapp.lib.NavTarget
import com.balanzhang.myapp.lib.Navigator

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val navigator = remember { Navigator(this, navController) }

            CompositionLocalProvider(LocalNavigator provides navigator) {
                MaterialTheme {
                    NavHost(navController = navController, startDestination = "second_home") {
                        composable("second_home") { SecondHomeScreen() }
                        composable("second_detail/{msg}") { backStackEntry ->
                            val msg = backStackEntry.arguments?.getString("msg") ?: ""
                            SecondDetailScreen(msg)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondHomeScreen() {
    val navigator = LocalNavigator.current
    Scaffold(topBar = { TopAppBar(title = { Text("Second Activity") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("This is a separate Activity", fontSize = 20.sp)
            Text("但它内部也可以用 Compose Navigation", fontSize = 14.sp)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.SecondDetail(msg = "Hello from Second Home")) }) {
                Text("Internal Compose Navigate")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.goBack() }) {
                Text("Finish Activity")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondDetailScreen(msg: String) {
    val navigator = LocalNavigator.current
    Scaffold(topBar = { TopAppBar(title = { Text("Second Detail") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(msg, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navigator.goBack() }) { Text("Go Back") }
        }
    }
}
