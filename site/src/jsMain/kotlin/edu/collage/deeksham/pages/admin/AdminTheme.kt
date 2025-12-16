package edu.collage.deeksham.pages.admin

import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*

/**
 * Admin Panel Theme Colors and Styling Utilities
 */
object AdminTheme {

    // Define a common contract so getColors has a typed result
    interface ThemeColors {
        val background: CSSColorValue
        val surface: CSSColorValue
        val surfaceVariant: CSSColorValue
        val primary: CSSColorValue
        val primaryLight: CSSColorValue
        val secondary: CSSColorValue
        val success: CSSColorValue
        val warning: CSSColorValue
        val danger: CSSColorValue
        val text: CSSColorValue
        val textSecondary: CSSColorValue
        val border: CSSColorValue
        val borderLight: CSSColorValue
        val shadow: CSSColorValue
        val shadowHover: CSSColorValue
        val divider: CSSColorValue

        // Explicit translucent tints for badges / selection states
        val primaryTint: CSSColorValue
        val successTint: CSSColorValue
        val warningTint: CSSColorValue
        val dangerTint: CSSColorValue
    }

    // Light Mode Colors
    object Light : ThemeColors {
        override val background = rgb(249, 250, 251)
        override val surface = Colors.White
        override val surfaceVariant = rgb(243, 244, 246)
        override val primary = rgb(59, 130, 246)
        override val primaryLight = rgb(191, 219, 254)
        override val secondary = rgb(139, 92, 246)
        override val success = rgb(16, 185, 129)
        override val warning = rgb(245, 158, 11)
        override val danger = rgb(239, 68, 68)
        override val text = Colors.Black
        override val textSecondary = rgb(107, 114, 128)
        override val border = rgb(229, 231, 235)
        override val borderLight = rgb(243, 244, 246)
        override val shadow = rgba(0, 0, 0, 0.1)
        override val shadowHover = rgba(0, 0, 0, 0.15)
        override val divider = rgb(229, 231, 235)

        // Tints
        override val primaryTint = rgba(191, 219, 254, 0.2)
        override val successTint = rgba(16, 185, 129, 0.1)
        override val warningTint = rgba(245, 158, 11, 0.1)
        override val dangerTint = rgba(239, 68, 68, 0.1)
    }

    // Dark Mode Colors
    object Dark : ThemeColors {
        // Background remains near-black for strong contrast
        override val background = rgb(17, 24, 39)
        // Lighten surfaces slightly to improve text contrast against them
        override val surface = rgb(36, 46, 62) // was 31,41,55
        override val surfaceVariant = rgb(62, 74, 92) // was 55,65,81
        // Keep brand hues similar but ensure they pop on dark backgrounds
        override val primary = rgb(96, 165, 250)
        override val primaryLight = rgb(59, 130, 246)
        override val secondary = rgb(167, 139, 250)
        override val success = rgb(34, 197, 94)
        override val warning = rgb(251, 191, 36)
        override val danger = rgb(248, 113, 113)
        // Brighten primary text and slightly brighten secondary text
        override val text = rgb(243, 244, 246)
        override val textSecondary = rgb(186, 193, 204) // was 156,163,175
        // Lighten borders/dividers for visibility on darker surfaces
        override val border = rgb(98, 110, 129) // was 75,85,99
        override val borderLight = rgb(80, 92, 110) // was 55,65,81
        // Slightly reduce shadow opacity for less muddy overlays
        override val shadow = rgba(0, 0, 0, 0.24) // was 0.3
        override val shadowHover = rgba(0, 0, 0, 0.38) // was 0.5
        override val divider = rgb(98, 110, 129) // was 75,85,99

        // Tints
        override val primaryTint = rgba(59, 130, 246, 0.22)
        override val successTint = rgba(34, 197, 94, 0.14)
        override val warningTint = rgba(251, 191, 36, 0.14)
        override val dangerTint = rgba(248, 113, 113, 0.14)
    }

    fun getColors(colorMode: ColorMode): ThemeColors = if (colorMode.isLight) Light else Dark
}

// Extension functions for theme-aware styling

fun Modifier.themeBackground(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.background(colors.background)
}

fun Modifier.themeSurface(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.background(colors.surface)
}

fun Modifier.themeSurfaceVariant(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.background(colors.surfaceVariant)
}

fun Modifier.themeText(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.color(colors.text)
}

fun Modifier.themeTextSecondary(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.color(colors.textSecondary)
}

fun Modifier.themeBorder(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.border(1.px, LineStyle.Solid, colors.border)
}

fun Modifier.themeBorderLight(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.border(1.px, LineStyle.Solid, colors.borderLight)
}

fun Modifier.themeDivider(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.borderBottom(1.px, LineStyle.Solid, colors.divider)
}

fun Modifier.themeShadow(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.boxShadow(0.px, 2.px, 8.px, 0.px, colors.shadow)
}

fun Modifier.themeShadowHover(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this.boxShadow(0.px, 8.px, 16.px, 0.px, colors.shadowHover)
}

fun Modifier.themeCard(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this
        .background(colors.surface)
        .borderRadius(12.px)
        .themeShadow(colorMode)
        .padding(20.px)
}

fun Modifier.themeInput(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this
        .background(colors.surfaceVariant)
        .color(colors.text)
        .themeBorder(colorMode)
        .borderRadius(6.px)
        .padding(12.px)
        .fontSize(14.px)
}

fun Modifier.themeButton(
    colorMode: ColorMode,
    variant: ButtonVariant = ButtonVariant.PRIMARY
): Modifier {
    val colors = AdminTheme.getColors(colorMode)

    val baseModifier = when (variant) {
        ButtonVariant.PRIMARY -> this
            .background(colors.primary)
            .color(Colors.White)
            .border(0.px)

        ButtonVariant.SECONDARY -> this
            .background(colors.surfaceVariant)
            .color(colors.text)
            .themeBorder(colorMode)

        ButtonVariant.DANGER -> this
            .background(colors.danger)
            .color(Colors.White)
            .border(0.px)

        ButtonVariant.SUCCESS -> this
            .background(colors.success)
            .color(Colors.White)
            .border(0.px)
    }

    return baseModifier
        .borderRadius(6.px)
        .padding(10.px, 16.px)
        .fontSize(14.px)
        .fontWeight(FontWeight.Medium)
        .cursor(Cursor.Pointer)
}

fun Modifier.themeBadge(
    colorMode: ColorMode,
    variant: BadgeVariant = BadgeVariant.PRIMARY
): Modifier {
    val colors = AdminTheme.getColors(colorMode)

    // Avoid Pair destructuring ambiguity by assigning explicitly
    val bgColor: CSSColorValue
    val textColor: CSSColorValue

    when (variant) {
        BadgeVariant.PRIMARY -> {
            bgColor = colors.primaryTint
            textColor = colors.primary
        }
        BadgeVariant.SUCCESS -> {
            bgColor = colors.successTint
            textColor = colors.success
        }
        BadgeVariant.WARNING -> {
            bgColor = colors.warningTint
            textColor = colors.warning
        }
        BadgeVariant.DANGER -> {
            bgColor = colors.dangerTint
            textColor = colors.danger
        }
    }

    return this
        .background(bgColor)
        .color(textColor)
        .padding(4.px, 12.px)
        .borderRadius(20.px)
        .fontSize(12.px)
        .fontWeight(FontWeight.Medium)
        .display(DisplayStyle.InlineBlock)
}

fun Modifier.themeStatCard(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this
        .background(colors.surface)
        .borderRadius(12.px)
        .themeShadow(colorMode)
        .padding(24.px)
}

fun Modifier.themeSidebar(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this
        .background(colors.surface)
        .boxShadow(2.px, 0.px, 10.px, 0.px, colors.shadow)
        .padding(20.px)
        .borderRight(1.px, LineStyle.Solid, colors.divider)
}

fun Modifier.themeSidebarItem(colorMode: ColorMode, isSelected: Boolean): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return if (isSelected) {
        this
            .background(colors.primaryTint)
            .color(colors.primary)
            .fontWeight(FontWeight.Medium)
    } else {
        this
            .background(Colors.Transparent)
            .color(colors.text)
            .themeTextSecondary(colorMode)
    }
        .padding(12.px, 16.px)
        .margin(bottom = 8.px)
        .borderRadius(8.px)
        .cursor(Cursor.Pointer)
}

fun Modifier.themeFormLabel(colorMode: ColorMode): Modifier {
    val colors = AdminTheme.getColors(colorMode)
    return this
        .color(colors.text)
        .fontSize(14.px)
        .fontWeight(FontWeight.Medium)
        .display(DisplayStyle.Block)
        .margin(bottom = 8.px)
}

enum class ButtonVariant {
    PRIMARY, SECONDARY, DANGER, SUCCESS
}

enum class BadgeVariant {
    PRIMARY, SUCCESS, WARNING, DANGER
}
