package com.aidl.test2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     * 1st way of creating the viewmodel object using Hilt
     * private val weatherViewModel: WeatherViewModel by viewModels()
     * */
    /**
     * 2nd way of creating the ViewModel object using Hilt by providing @param defaultViewModelProviderFactory
     * in ViewModelProvider(this,defaultViewModelProviderFactory)[WeatherViewModel::class.java]
     * */
    lateinit var weatherViewModel: WeatherViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        /**
         * Do not create the viewmodel manually
         * like this weatherViewModel = ViewModelProvider(this)[WeatherViewModel::class.java]
         * */

        weatherViewModel = ViewModelProvider(this,defaultViewModelProviderFactory)[WeatherViewModel::class.java]

        setContent {

            MyUi(viewModel = weatherViewModel)

        }

    }
}

@Composable
fun MyUi(viewModel: WeatherViewModel) {
    var latitude by remember {
        mutableStateOf("")
    }

    var longitude by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp)
    ) {
        MyTextField(value = latitude, onValueChange = { latitude = it })
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(1.dp)
        )
        MyTextField(value = longitude, onValueChange = { longitude = it })
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(1.dp)
        )

        Button(onClick = {
            viewModel.getWeatherDetails(
                latitude = latitude.toDouble(),
                longitude = longitude.toDouble()
            )
        }, enabled = latitude.isNotEmpty() && longitude.isNotEmpty()) {
            Text(
                text = "Submit", style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.SansSerif
                )
            )
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTextField(value: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(8.dp),
        label = {
            Text(
                text = "Enter the value", style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.SansSerif
                )
            )
        }
    )
}

@Composable
fun MyButton() {
    Button(onClick = { }) {
        Text(
            text = "Submit", style = TextStyle(
                fontSize = 16.sp,
                fontStyle = FontStyle.Normal,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif
            )
        )
    }
}