package com.example.jetpacktutorial

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpacktutorial.ui.theme.JetPackTutorialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPackTutorialTheme {
                UnitConverterApp()
            }
        }
    }
}

@Composable
fun UnitConverterApp() {
    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    var inputUnit by remember { mutableStateOf("Meters") }
    var outputUnit by remember { mutableStateOf("Centimeters") }
    var isInputExpanded by remember { mutableStateOf(false) }
    var isOutputExpanded by remember { mutableStateOf(false) }

    val units = listOf("Meters", "Centimeters", "Kilometers", "Feet", "Inches")

    // Conversion factors relative to Meters
    val conversionFactors = mapOf(
        "Meters" to 1.0,
        "Centimeters" to 0.01,
        "Kilometers" to 1000.0,
        "Feet" to 0.3048,
        "Inches" to 0.0254
    )

    @SuppressLint("DefaultLocale")
    fun convertUnits() {
        val inputDouble = inputValue.toDoubleOrNull() ?: 0.0
        val inputFactor = conversionFactors[inputUnit] ?: 1.0
        val outputFactor = conversionFactors[outputUnit] ?: 1.0

        val metersValue = inputDouble * inputFactor
        val convertedValue = metersValue / outputFactor
        outputValue = String.format("%.2f", convertedValue)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Unit Converter", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        // Input field
        OutlinedTextField(
            value = inputValue,
            onValueChange = {
                inputValue = it
                convertUnits()
            },
            label = { Text("Enter Value") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Input Unit Dropdown
        Box(modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.TopStart)) {
            Button(
                onClick = { isInputExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(inputUnit, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
            }
            DropdownMenu(
                expanded = isInputExpanded,
                onDismissRequest = { isInputExpanded = false }
            ) {
                units.forEach { unit ->
                    DropdownMenuItem(
                        text = { Text(unit) },
                        onClick = {
                            inputUnit = unit
                            isInputExpanded = false
                            convertUnits()
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Output Unit Dropdown
        Box(modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.TopStart)) {
            Button(
                onClick = { isOutputExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(outputUnit, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
            }
            DropdownMenu(
                expanded = isOutputExpanded,
                onDismissRequest = { isOutputExpanded = false }
            ) {
                units.forEach { unit ->
                    DropdownMenuItem(
                        text = { Text(unit) },
                        onClick = {
                            outputUnit = unit
                            isOutputExpanded = false
                            convertUnits()
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Output Display
        Text(
            text = "$inputValue $inputUnit = $outputValue $outputUnit",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    JetPackTutorialTheme {
        UnitConverterApp()
    }
}
