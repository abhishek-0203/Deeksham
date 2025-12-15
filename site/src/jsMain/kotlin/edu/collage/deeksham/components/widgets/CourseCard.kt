package edu.collage.deeksham.components.widgets

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.models.Course
import edu.collage.deeksham.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import com.varabyte.kobweb.compose.ui.toAttrs
import kotlinx.browser.window

@Composable
fun CourseCard(course: Course) {
    val hovered = remember { mutableStateOf(false) }

    Div(
        Modifier
            .borderRadius(16.px)
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .border(1.px, LineStyle.Solid, Color.rgb(0, 0, 0).copyf(alpha = if (hovered.value) 0.14f else 0.08f))
            .boxShadow(
                if (hovered.value) 0.px else 0.px,
                if (hovered.value) 14.px else 8.px,
                if (hovered.value) 32.px else 24.px,
                0.px,
                rgba(0, 0, 0, if (hovered.value) 0.12 else 0.08)
            )
            .overflow(Overflow.Hidden)
            .transition { duration(200.ms) }
            .onMouseOver { hovered.value = true }
            .onMouseOut { hovered.value = false }
            .onClick { window.location.href = "/courses/${course.slug}" }
            .toAttrs()
    ) {
        // Image banner if available
        if (!course.image.isNullOrEmpty()) {
            Img(src = course.image, alt = course.title, attrs = Modifier
                .width(100.percent)
                .height(160.px)
                .objectFit(ObjectFit.Cover)
                .toAttrs()
            )
        }

        Div(Modifier.padding(1.25.cssRem, 1.5.cssRem).toAttrs()) {
            H3(attrs = Modifier.fontSize(1.4.cssRem).margin(0.px).toAttrs()) { Text(course.title) }

            if (!course.summary.isNullOrEmpty()) {
                P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.9).lineHeight(1.6).margin(0.5.cssRem, 0.px).toAttrs()) {
                    Text(course.summary)
                }
            }

            // Chips
            Div(Modifier.display(DisplayStyle.Flex).gap(0.5.cssRem).flexWrap(FlexWrap.Wrap).margin(top = 0.75.cssRem).toAttrs()) {
                if (!course.duration.isNullOrEmpty()) {
                    Chip("📚 ${course.duration}")
                }
                if (course.credits != null) {
                    Chip("🎓 ${course.credits} Credits")
                }
                course.tags.take(3).forEach { tag -> Chip("#${tag}") }
            }

            // CTA (kept for accessibility and explicit navigation)
            Link(
                "/courses/${course.slug}",
                "View Details →",
                Modifier.color(ColorMode.current.toSitePalette().brand.accent).fontSize(1.cssRem).margin(top = 1.cssRem)
            )
        }
    }
}

@Composable
private fun Chip(text: String) {
    Div(
        Modifier
            .padding(0.35.cssRem, 0.7.cssRem)
            .borderRadius(999.px)
            .backgroundColor(rgba(66, 135, 245, 0.12))
            .color(ColorMode.current.toSitePalette().brand.primary)
            .fontSize(0.85.cssRem)
            .toAttrs()
    ) { Text(text) }
}
