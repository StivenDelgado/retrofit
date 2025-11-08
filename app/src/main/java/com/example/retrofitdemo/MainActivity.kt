package com.example.retrofitdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofitdemo.di.AppContainer
import com.example.retrofitdemo.presentation.ui.PokemonRoute
import com.example.retrofitdemo.presentation.viewmodel.PokemonViewModel
import com.example.retrofitdemo.presentation.viewmodel.PokemonViewModelFactory
import com.example.retrofitdemo.ui.theme.RetrofitDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RetrofitDemoApp()
        }
    }
}

@Composable
fun RetrofitDemoApp() {
    RetrofitDemoTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val viewModel: PokemonViewModel = viewModel(factory = PokemonViewModelFactory(AppContainer.pokemonRepository))
            PokemonRoute(viewModel = viewModel)
        }
    }
}
