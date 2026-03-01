package com.example.education

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.education.data.CityRepository
import com.example.education.data.Params
import com.example.education.ui.screen.CityPagerScreen
import com.example.education.ui.theme.EducationTheme
import com.example.education.ui.viewmodel.CityPagerViewModel

class MainActivity : ComponentActivity() {
    private companion object {
        const val TAG = "MainActivityLifecycle"
    }

    private val cityPagerViewModel: CityPagerViewModel by viewModels()
    private var currentLifecycleEvent by mutableStateOf("Not created yet")
    private val lifecycleHistory = mutableStateListOf<String>()

    private fun recordLifecycle(event: String) {
        currentLifecycleEvent = event
        lifecycleHistory.add(0, event)
        Log.d(TAG, event)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        recordLifecycle("onCreate")

        setContent {
            EducationTheme {
                CityPagerScreen(
                    cities = CityRepository.russianCities,
                    initialCityIndex = CityRepository.initialCityIndex,
                    currentLifecycleEvent = currentLifecycleEvent,
                    lifecycleHistory = lifecycleHistory,
                    onResultButtonClick = ::openWeatherInBrowser
                )
            }
        }
    }

    private fun openWeatherInBrowser(city: String, selectedParam: Params) {
        val weatherUrl = cityPagerViewModel.buildWeatherUrl(city, selectedParam)
        val openWeatherIntent = Intent(Intent.ACTION_VIEW, Uri.parse(weatherUrl)).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
        }

        try {
            startActivity(openWeatherIntent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, getString(R.string.browser_not_found), Toast.LENGTH_LONG).show()
        }
    }

    override fun onStart() {
        super.onStart()
        recordLifecycle("onStart")
    }


    override fun onResume() {
        super.onResume()
        recordLifecycle("onResume")
    }

    override fun onPause() {
        recordLifecycle("onPause")
        super.onPause()
    }

    override fun onStop() {
        recordLifecycle("onStop")
        super.onStop()
    }

    override fun onRestart() {
        super.onRestart()
        recordLifecycle("onRestart")
    }

    override fun onDestroy() {
        recordLifecycle("onDestroy")
        super.onDestroy()
    }
}
