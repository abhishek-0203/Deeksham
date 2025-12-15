package edu.collage.deeksham.components.ui

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.theme.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import com.varabyte.kobweb.compose.css.Cursor

/**
 * Modern gradient hero section
 */
@Composable
fun GradientHero(
    title: String,
    subtitle: String
) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
    ) {
        Column(Modifier.gap(1.5.cssRem)) {
            SpanText(
                title,
                modifier = Modifier
                    .fontSize(3.5.cssRem)
                    .fontWeight(800)
                    .color(ColorMode.current.textPrimary())
            )
            SpanText(
                subtitle,
                modifier = Modifier
                    .fontSize(1.25.cssRem)
                    .color(ColorMode.current.textSecondary())
                    .maxWidth(800.px)
                    .lineHeight(1.6)
            )
        }
    }
}

/**
 * Modern card with hover effects
 */
@Composable
fun ModernCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Div(
        modifier
            .padding(2.cssRem)
            .borderRadius(16.px)
            .backgroundColor(ColorMode.current.surface())
            .border(1.px, LineStyle.Solid, ColorMode.current.border())
            .boxShadow(0.px, 8.px, 24.px, 0.px, rgba(0, 0, 0, 0.08))
            .transition { duration(200.ms) }
            .toAttrs()
    ) {
        content()
    }
}

/**
 * Call-to-action button
 */
@Composable
fun CTAButton(
    text: String,
    onClick: () -> Unit = {},
    primary: Boolean = true,
    size: ButtonSize = ButtonSize.MEDIUM
) {
    val bgColor = if (primary) ColorTheme.primaryBlue else ColorTheme.accentOrange
    val pad = when (size) {
        ButtonSize.SMALL -> 0.6.cssRem to 1.2.cssRem
        ButtonSize.MEDIUM -> 0.875.cssRem to 1.75.cssRem
        ButtonSize.LARGE -> 1.cssRem to 2.5.cssRem
    }

    Div(
        Modifier
            .padding(topBottom = pad.first, leftRight = pad.second)
            .borderRadius(12.px)
            .backgroundColor(bgColor)
            .color(rgba(255, 255, 255, 1.0))
            .fontSize(when (size) {
                ButtonSize.SMALL -> 0.875.cssRem
                ButtonSize.MEDIUM -> 1.cssRem
                ButtonSize.LARGE -> 1.125.cssRem
            })
            .fontWeight(700)
            .cursor(Cursor.Pointer)
            .boxShadow(0.px, 10.px, 24.px, 0.px, rgba(59, 130, 246, 0.35))
            .transition { duration(200.ms) }
            .onClick { onClick() }
            .toAttrs()
    ) {
        SpanText(text)
    }
}

enum class ButtonSize { SMALL, MEDIUM, LARGE }

/**
 * Stat card with icon
 */
@Composable
fun StatCard(
    icon: String,
    value: String,
    label: String,
    accentColor: CSSColorValue = ColorTheme.primaryBlue
) {
    ModernCard(Modifier.minWidth(240.px)) {
        Column(Modifier.gap(0.75.cssRem)) {
            SpanText(icon, Modifier.fontSize(3.cssRem))
            SpanText(
                value,
                Modifier.fontSize(2.5.cssRem).fontWeight(800).color(accentColor)
            )
            SpanText(
                label,
                Modifier.fontSize(1.cssRem).color(ColorMode.current.textSecondary())
            )
        }
    }
}

/**
 * Feature card with icon
 */
@Composable
fun FeatureCard(
    icon: String,
    title: String,
    description: String
) {
    ModernCard(Modifier.fillMaxWidth()) {
        Column(Modifier.gap(1.cssRem)) {
            Div(
                Modifier
                    .width(60.px)
                    .height(60.px)
                    .borderRadius(12.px)
                    .backgroundColor(rgba(59, 130, 246, 0.1))
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .fontSize(2.cssRem)
                    .toAttrs()
            ) { SpanText(icon) }

            SpanText(
                title,
                Modifier.fontSize(1.5.cssRem).fontWeight(700).color(ColorMode.current.textPrimary())
            )

            SpanText(
                description,
                Modifier.fontSize(1.cssRem).color(ColorMode.current.textSecondary()).lineHeight(1.6)
            )
        }
    }
}

/**
 * Badge component
 */
@Composable
fun Badge(text: String, color: CSSColorValue = ColorTheme.primaryBlue) {
    Div(
        Modifier
            .padding(0.5.cssRem, 1.cssRem)
            .borderRadius(999.px)
            .backgroundColor(rgba(59, 130, 246, 0.1))
            .color(color)
            .fontSize(0.875.cssRem)
            .fontWeight(600)
            .toAttrs()
    ) { SpanText(text) }
}
