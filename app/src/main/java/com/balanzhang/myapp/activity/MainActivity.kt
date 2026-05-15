package com.balanzhang.myapp.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.balanzhang.myapp.lib.LocalNavigator
import com.balanzhang.myapp.lib.NavTarget
import com.balanzhang.myapp.lib.Navigator

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val navigator = remember { Navigator(this, navController) }

            CompositionLocalProvider(LocalNavigator provides navigator) {
                MaterialTheme {
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") { HomeScreen() }
                        composable("settings") { SettingsScreen() }
                        composable("detail/{id}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                            DetailScreen(id)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val navigator = LocalNavigator.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("Home") }) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Navigator Demo", fontSize = 22.sp)
            Spacer(modifier = Modifier.height(24.dp))

            // Compose 内部路由
            Button(onClick = { navigator.navigateTo(NavTarget.Detail(42)) }) {
                Text("Go to Detail (Compose)")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.Settings) }) {
                Text("Go to Settings (Compose)")
            }
            Spacer(modifier = Modifier.height(16.dp))

            // 跨 Activity
            Button(onClick = { navigator.navigateTo(NavTarget.SecondActivity) }) {
                Text("Open Second Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.WebView("https://www.djy.gov.cn/")) }) {
                Text("Open Web Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.FlutterPageActivity) }) {
                Text("Open Flutter Page Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.FlutterFragmentActivity) }) {
                Text("Open Flutter Fragment Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.KuiklyRenderActivity) }) {
                Text("Open Kuikly Render Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.KuiklyViewActivity) }) {
                Text("Open Kuikly View Activity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { navigator.navigateTo(NavTarget.ReactNativeFragmentActivity) }) {
                Text("Open React Native Page Activity")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(id: Int) {
    val navigator = LocalNavigator.current
    Scaffold(topBar = { TopAppBar(title = { Text("Detail") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Detail Page #$id", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navigator.goBack() }) { Text("Go Back") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    val navigator = LocalNavigator.current
    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Settings Page", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navigator.goBack() }) { Text("Go Back") }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHome() {
    MaterialTheme {
        HomeScreen()
    }
}
