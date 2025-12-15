package edu.collage.deeksham.theme

import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.CSSColorValue
import org.jetbrains.compose.web.css.rgba

/**
 * Enhanced color theme system for scalable, attractive UI
 */
object ColorTheme {
    // Primary Brand Colors
    val primaryBlue = rgba(59, 130, 246, 1.0) // Vibrant blue
    val primaryDeep = rgba(37, 99, 235, 1.0) // Deep blue
    val primaryLight = rgba(147, 197, 253, 1.0) // Light blue
    val primaryGradientStart = rgba(59, 130, 246, 1.0)
    val primaryGradientEnd = rgba(147, 51, 234, 1.0) // Purple accent

    // Secondary Colors
    val accentOrange = rgba(249, 115, 22, 1.0)
    val accentGreen = rgba(34, 197, 94, 1.0)
    val accentPurple = rgba(168, 85, 247, 1.0)
    val accentYellow = rgba(234, 179, 8, 1.0)

    // Neutral Colors - Light Mode
    val lightBackground = rgba(255, 255, 255, 1.0)
    val lightSurface = rgba(249, 250, 251, 1.0)
    val lightSurfaceElevated = rgba(243, 244, 246, 1.0)
    val lightTextPrimary = rgba(17, 24, 39, 1.0)
    val lightTextSecondary = rgba(55, 65, 81, 1.0)
    val lightTextMuted = rgba(107, 114, 128, 1.0)
    val lightBorder = rgba(229, 231, 235, 1.0)

    // Neutral Colors - Dark Mode
    val darkBackground = rgba(17, 24, 39, 1.0)
    val darkSurface = rgba(31, 41, 55, 1.0)
    val darkSurfaceElevated = rgba(55, 65, 81, 1.0)
    val darkTextPrimary = rgba(249, 250, 251, 1.0)
    val darkTextSecondary = rgba(209, 213, 219, 1.0)
    val darkTextMuted = rgba(156, 163, 175, 1.0)
    val darkBorder = rgba(75, 85, 99, 1.0)

    // Status Colors
    val success = rgba(34, 197, 94, 1.0)
    val warning = rgba(234, 179, 8, 1.0)
    val error = rgba(239, 68, 68, 1.0)
    val info = rgba(59, 130, 246, 1.0)
}

/**
 * Theme-aware color accessors
 */
fun ColorMode.surface() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightSurface
    ColorMode.DARK -> ColorTheme.darkSurface
}

fun ColorMode.surfaceElevated() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightSurfaceElevated
    ColorMode.DARK -> ColorTheme.darkSurfaceElevated
}

fun ColorMode.textPrimary() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightTextPrimary
    ColorMode.DARK -> ColorTheme.darkTextPrimary
}

fun ColorMode.textSecondary() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightTextSecondary
    ColorMode.DARK -> ColorTheme.darkTextSecondary
}

fun ColorMode.textMuted() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightTextMuted
    ColorMode.DARK -> ColorTheme.darkTextMuted
}

fun ColorMode.border() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightBorder
    ColorMode.DARK -> ColorTheme.darkBorder
}

fun ColorMode.background() = when (this) {
    ColorMode.LIGHT -> ColorTheme.lightBackground
    ColorMode.DARK -> ColorTheme.darkBackground
}

