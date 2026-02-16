package com.hanyajasa.ceritanabidanrasul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hanyajasa.ceritanabidanrasul.data.Prophet
import com.hanyajasa.ceritanabidanrasul.ui.ProphetDetailScreen
import com.hanyajasa.ceritanabidanrasul.ui.ProphetListScreen
import com.hanyajasa.ceritanabidanrasul.ui.theme.CeritaNabiDanRasulTheme
import com.hanyajasa.ceritanabidanrasul.viewmodel.ProphetViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CeritaNabiDanRasulTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: ProphetViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "prophet_list"
                    ) {
                        composable("prophet_list") {
                            ProphetListScreen(
                                onProphetClick = { prophet ->
                                    viewModel.selectProphet(prophet)
                                    navController.navigate("prophet_detail")
                                }
                            )
                        }
                        composable("prophet_detail") {
                            val selectedProphet = viewModel.selectedProphet
                            if (selectedProphet != null) {
                                ProphetDetailScreen(
                                    prophet = selectedProphet,
                                    onBackClick = {
                                        navController.popBackStack()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
