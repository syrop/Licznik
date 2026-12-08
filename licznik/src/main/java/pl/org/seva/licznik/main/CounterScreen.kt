package pl.org.seva.licznik.main

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import pl.org.seva.licznik.R

@Composable
fun LicznikTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = if (darkTheme) {
        dynamicDarkColorScheme(context)
    } else {
        dynamicLightColorScheme(context)
    }
    MaterialTheme(
        colorScheme = colorScheme,
        content = content,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(
    count: Int,
    fadeOutCount: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var menuExpanded by remember { mutableStateOf(value = false) }
    val isDark = isSystemInDarkTheme()
    val buttonColor = if (isDark) {
        colorResource(com.google.android.material.R.color.material_dynamic_primary20)
    } else {
        MaterialTheme.colorScheme.primary
    }
    val appTitle = stringResource(R.string.first_label)
    val resetLabel = stringResource(R.string.first_reset)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = appTitle) },
                actions = {
                    IconButton(onClick = { menuExpanded = true }) {
                        Text(
                            text = "⋮",
                            fontSize = 24.sp,
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                    ) {
                        DropdownMenuItem(
                            text = { Text(text = resetLabel) },
                            onClick = {
                                menuExpanded = false
                                onReset()
                            },
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.White),
                contentAlignment = Alignment.Center,
            ) {
                val alphaFadeIn = remember { Animatable(0f) }
                val alphaFadeOut = remember { Animatable(0f) }
                LaunchedEffect(count) {
                    alphaFadeIn.snapTo(0f)
                    alphaFadeIn.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(),
                    )
                }
                LaunchedEffect(fadeOutCount) {
                    alphaFadeOut.snapTo(1f)
                    alphaFadeOut.animateTo(
                        targetValue = 0f,
                        animationSpec = spring(),
                    )
                }

                Text(
                    text = count.toString(),
                    color = Color.Black,
                    fontSize = 144.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier = Modifier.graphicsLayer { this.alpha = alphaFadeIn.value },
                )
                if (fadeOutCount >= 0) {
                    Text(
                        text = fadeOutCount.toString(),
                        color = Color.Black,
                        fontSize = 144.sp,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        modifier = Modifier.graphicsLayer { this.alpha = alphaFadeOut.value },
                    )
                }
            }
            Button(
                onClick = onIncrement,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .semantics { contentDescription = appTitle },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                contentPadding = PaddingValues(),
            ) {}
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CounterScreenPreview() {
    LicznikTheme {
        CounterScreen(
            count = 0,
            fadeOutCount = -1,
            onIncrement = {},
            onReset = {},
        )
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CounterScreenDarkPreview() {
    LicznikTheme(darkTheme = true) {
        CounterScreen(
            count = 0,
            fadeOutCount = -1,
            onIncrement = {},
            onReset = {},
        )
    }
}
