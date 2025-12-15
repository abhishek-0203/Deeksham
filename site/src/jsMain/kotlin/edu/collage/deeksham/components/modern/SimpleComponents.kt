package edu.collage.deeksham.components.modern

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
import com.varabyte.kobweb.compose.css.TextAlign

@Composable
fun SimpleHero(title: String, subtitle: String) {
    Box(
        Modifier
            // Full viewport hero
            .minHeight(100.vh)
            .fillMaxWidth()
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .padding(topBottom = 6.cssRem, leftRight = 2.cssRem)
            // Solid surface background for reliability
            .backgroundColor(ColorMode.current.surface())
            .boxShadow(0.px, 12.px, 40.px, 0.px, rgba(0, 0, 0, 0.10))
    ) {
        Column(
            Modifier
                .maxWidth(64.cssRem)
                .margin(leftRight = 2.cssRem)
                .gap(1.75.cssRem)
                .textAlign(TextAlign.Center)
        ) {
            SpanText(
                title,
                Modifier
                    .fontSize(4.25.cssRem)
                    .fontWeight(800)
                    .lineHeight(1.1)
                    .letterSpacing(0.02.cssRem)
                    .color(ColorMode.current.textPrimary())
                    .transition { duration(200.ms) }
            )
            SpanText(
                subtitle,
                Modifier
                    .fontSize(1.25.cssRem)
                    .lineHeight(1.7)
                    .color(ColorMode.current.textSecondary())
            )
        }
    }
}

@Composable
fun SimpleCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Div(
        modifier
            .padding(2.cssRem)
            .borderRadius(18.px)
            .backgroundColor(ColorMode.current.surface())
            .border(1.px, LineStyle.Solid, ColorMode.current.border())
            .boxShadow(0.px, 10.px, 28.px, 0.px, rgba(0, 0, 0, 0.10))
            .transition { duration(200.ms) }
            .toAttrs()
    ) {
        content()
    }
}

@Composable
fun SimpleButton(text: String, onClick: () -> Unit = {}) {
    Div(
        Modifier
            .padding(1.cssRem, 2.cssRem)
            .borderRadius(16.px)
            // Reliable solid brand color
            .backgroundColor(rgb(59, 130, 246)) // Tailwind-ish blue-500
            .color(rgba(255, 255, 255, 1.0))
            .fontSize(1.05.cssRem)
            .fontWeight(700)
            .letterSpacing(0.02.cssRem)
            .boxShadow(0.px, 10.px, 24.px, 0.px, rgba(0, 0, 0, 0.15))
            .transition { duration(180.ms) }
            .cursor(Cursor.Pointer)
            .onClick { onClick() }
            .toAttrs()
    ) {
        SpanText(text)
    }
}
