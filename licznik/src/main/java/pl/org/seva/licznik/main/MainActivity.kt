package pl.org.seva.licznik.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {

    private val vm by viewModels<CounterVM>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LicznikTheme {
                val count by vm.counter.collectAsStateWithLifecycle()
                val fadeOutCount by vm.fadeOutCounter.collectAsStateWithLifecycle()
                CounterScreen(
                    count = count,
                    fadeOutCount = fadeOutCount,
                    onIncrement = vm::increment,
                    onReset = vm::reset,
                )
            }
        }
    }
}
