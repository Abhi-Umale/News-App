package com.example.newsapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF0000),        //Red
    secondary = Color(0xFFAEAEAE),      //Light Gray
    tertiary = Color(0xFF027FC0),       //Blue LatestNews
    onPrimary = Color(0xFFE2E2E2),      //Grayish Color(Icon)
    background = Color(0xFFF8F8FA),     //WhiteButton
    onBackground = Color(0xFFFF9900),   //Button Color
    surface = Color(0xFFFFFFFF),        //Background
    onSurface = Color(0xFFE5E6EB),      //White

)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFFF0000),        //Red
    secondary = Color(0xFF8F8D8D),      //Light Gray
    tertiary = Color(0xFF0468AD),       //Blue LatestNews
    onPrimary = Color(0xFF434343),      //Grayish Color(Icon)
    background = Color(0xFFF8F8FA),     //WhiteButton
    onBackground = Color(0xFFFF9900),   //Button Color
    surface = Color(0xFF000000),        //Background
    onSurface = Color(0xFFE5E6EB),


    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun NewsAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}