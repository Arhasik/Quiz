package com.example.dailyquiz

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.example.dailyquiz.ui.FilterViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private lateinit var navController: NavController
    private var onFilterCompleted: Boolean = false
    var category: String = ""
    var complexity: String = ""
    private val viewModel by viewModel<FilterViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        category = viewModel.gateFilterCategory()
        complexity = viewModel.gateFilterComplexity()
        if (category.isNotEmpty() && complexity.isNotEmpty()) {
            onFilterCompleted = true
        }
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.fragment_container) as NavHostFragment
        navController = navHostFragment.navController


        navController.graph =
            navController.navInflater.inflate(R.navigation.navigation_graph).apply {
                setStartDestination(R.id.filterFragment)

            }
    }
}