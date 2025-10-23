package com.example.gestionestudiantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.material3.Surface
import com.example.gestionestudiantes.data.local.database.AppDatabase
import com.example.gestionestudiantes.data.repository.EstudianteRepository
import com.example.gestionestudiantes.ui.screens.PantallaEstudiantes
import com.example.gestionestudiantes.ui.viewmodel.EstudianteViewModel
import com.example.gestionestudiantes.ui.viewmodel.EstudianteViewModelFactory

class MainActivity : ComponentActivity() {

    // Inicialización lazy de dependencias
    private val database by lazy {
        AppDatabase.getDatabase(this)
    }

    private val repository by lazy {
        EstudianteRepository(database.estudianteDao())
    }

    private val viewModel by viewModels<EstudianteViewModel> {
        EstudianteViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaEstudiantes(viewModel = viewModel)
                }
            }
        }
    }
}