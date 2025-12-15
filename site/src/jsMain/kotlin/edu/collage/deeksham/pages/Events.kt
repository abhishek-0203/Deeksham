package edu.collage.deeksham.pages

import androidx.compose.runtime.*
import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.models.Event
import edu.collage.deeksham.toSitePalette
import edu.collage.deeksham.utils.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

val EventsGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(2.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
}

@InitRoute
fun initEventsPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Events & Announcements"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun EventsPage() {
    val eventsState = remember { mutableStateOf<List<Event>>(emptyList()) }
    var selectedCategory by remember { mutableStateOf("All") }

    // Sample data
    LaunchedEffect(Unit) {
        eventsState.value = listOf(
            Event(
                id = "1",
                title = "Annual Tech Fest 2024",
                description = "Join us for three days of innovation, competitions, and tech workshops. Featuring hackathons, coding contests, and keynote speeches from industry leaders.",
                date = "2024-03-15",
                time = "9:00 AM - 6:00 PM",
                venue = "Main Auditorium & Campus Grounds",
                category = "technical"
            ),
            Event(
                id = "2",
                title = "Cultural Festival - Kaleidoscope",
                description = "Celebrate diversity with music, dance, drama, and art exhibitions. Open to all students with prizes for winners.",
                date = "2024-04-10",
                time = "10:00 AM - 8:00 PM",
                venue = "Open Air Theatre",
                category = "cultural"
            ),
            Event(
                id = "3",
                title = "Annual Sports Day",
                description = "Inter-departmental sports competitions including cricket, football, basketball, athletics, and more.",
                date = "2024-02-20",
                time = "7:00 AM - 5:00 PM",
                venue = "Sports Complex",
                category = "sports"
            ),
            Event(
                id = "4",
                title = "Placement Drive - TCS",
                description = "Campus recruitment drive by Tata Consultancy Services for final year students. Registration mandatory.",
                date = "2024-03-25",
                time = "10:00 AM - 4:00 PM",
                venue = "Seminar Hall A & B",
                category = "academic"
            ),
            Event(
                id = "5",
                title = "Workshop on Machine Learning",
                description = "Two-day intensive workshop on ML fundamentals, algorithms, and practical applications. Certificate provided.",
                date = "2024-03-05",
                time = "9:00 AM - 5:00 PM",
                venue = "Computer Lab 1",
                category = "technical"
            ),
            Event(
                id = "6",
                title = "Guest Lecture on Entrepreneurship",
                description = "Inspiring session by successful entrepreneurs. Learn about startup ecosystem, funding, and building scalable businesses.",
                date = "2024-02-28",
                time = "2:00 PM - 4:00 PM",
                venue = "Main Auditorium",
                category = "academic"
            ),
            Event(
                id = "7",
                title = "Blood Donation Camp",
                description = "Annual blood donation drive in association with Red Cross. Every drop counts. Save lives, donate blood.",
                date = "2024-03-12",
                time = "9:00 AM - 3:00 PM",
                venue = "Medical Center",
                category = "general"
            ),
            Event(
                id = "8",
                title = "National Science Day Celebration",
                description = "Science exhibitions, project presentations, and interactive sessions celebrating scientific achievements.",
                date = "2024-02-28",
                time = "10:00 AM - 5:00 PM",
                venue = "Science Block",
                category = "academic"
            )
        )
    }

    val categories = listOf("All", "technical", "cultural", "sports", "academic", "general")
    val filteredEvents = if (selectedCategory == "All") {
        eventsState.value
    } else {
        eventsState.value.filter { it.category == selectedCategory }
    }

    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(500.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(245, 158, 11),
                        to = rgb(251, 191, 36)
                    )
                )
                .position(Position.Relative)
        ) {
            // Decorative circles
            Box(
                Modifier
                    .position(Position.Absolute)
                    .top(10.percent)
                    .left(5.percent)
                    .size(250.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.1))
            )

            Box(
                Modifier
                    .position(Position.Absolute)
                    .bottom(15.percent)
                    .right(8.percent)
                    .size(180.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.08))
            )

            // Content
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
                    .gap(2.cssRem)
                    .zIndex(1),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon Badge
                Box(
                    Modifier
                        .size(110.px)
                        .borderRadius(50.percent)
                        .backgroundColor(Colors.White.copyf(alpha = 0.2f))
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .boxShadow(
                            offsetX = 0.px,
                            offsetY = 4.px,
                            blurRadius = 20.px,
                            color = rgba(0, 0, 0, 0.15)
                        )
                ) {
                    SpanText(
                        "📅",
                        Modifier.fontSize(4.cssRem)
                    )
                }

                H1(attrs = Modifier
                    .fontSize(3.5.cssRem)
                    .fontWeight(900)
                    .color(Colors.White)
                    .textAlign(TextAlign.Center)
                    .letterSpacing((-0.02).cssRem)
                    .margin(0.px)
                    .lineHeight(1.2)
                    .toAttrs()
                ) {
                    Text("Events & Announcements")
                }

                P(attrs = Modifier
                    .fontSize(1.3.cssRem)
                    .color(Colors.White.copyf(alpha = 0.95f))
                    .textAlign(TextAlign.Center)
                    .maxWidth(800.px)
                    .lineHeight(1.6)
                    .margin(0.px)
                    .toAttrs()
                ) {
                    Text("Stay updated with the latest happenings, events, and exciting opportunities at Deeksham College")
                }
            }
        }

        // Main Content (edge-to-edge)
        Div(
            Modifier
                .fillMaxWidth()
                // remove side padding and maxWidth/margin
                .padding(topBottom = 3.cssRem)
                .toAttrs()
        ) {
            Column(Modifier.gap(3.cssRem)) {
                // Category Filter
                Row(
                    Modifier
                        .gap(1.cssRem)
                        .flexWrap(FlexWrap.Wrap)
                        .justifyContent(JustifyContent.Center)
                        .margin(bottom = 2.cssRem)
                ) {
                    categories.forEach { category ->
                        Div(
                            Modifier
                                .padding(0.8.cssRem, 1.5.cssRem)
                                .borderRadius(25.px)
                                .backgroundColor(
                                    if (category == selectedCategory)
                                        ColorMode.current.toSitePalette().brand.primary
                                    else
                                        ColorMode.current.toSitePalette().nearBackground
                                )
                                .color(
                                    if (category == selectedCategory)
                                        rgba(255, 255, 255, 1.0)
                                    else
                                        when (ColorMode.current) {
                                            ColorMode.LIGHT -> rgba(0, 0, 0, 1.0)
                                            ColorMode.DARK -> rgba(255, 255, 255, 1.0)
                                        }
                                )
                                .cursorPointer()
                                .onClick { selectedCategory = category }
                                .fontWeightMedium()
                                .toAttrs()
                        ) {
                            Text(category)
                        }
                    }
                }

                // Events Grid
                if (filteredEvents.isEmpty()) {
                    Div(
                        Modifier
                            .textCenter()
                            .padding(3.cssRem)
                            .toAttrs()
                    ) {
                        SpanText("No events found in this category", Modifier.fontSize(1.2.cssRem).opacity(0.7))
                    }
                } else {
                    Div(EventsGridStyle.toModifier().toAttrs()) {
                        filteredEvents.forEach { event ->
                            EventCard(event)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EventCard(event: Event) {
    Div(
        Modifier
            .padding(2.cssRem)
            .borderRadius(12.px)
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cardShadow()
            .toAttrs()
    ) {
        Column(Modifier.gap(1.cssRem)) {
            // Category Badge
            Div(
                Modifier
                    .display(DisplayStyle.InlineBlock)
                    .padding(0.4.cssRem, 1.cssRem)
                    .borderRadius(20.px)
                    .backgroundColor(getCategoryColor(event.category))
                    .color(rgba(255, 255, 255, 1.0))
                    .fontSize(0.85.cssRem)
                    .fontWeightMedium()
                    .toAttrs()
            ) {
                Text(event.category)
            }

            // Title
            H3(attrs = Modifier.fontSize(1.5.cssRem).margin(0.px).toAttrs()) {
                Text(event.title)
            }

            // Date & Time
            Row(Modifier.gap(1.5.cssRem).flexWrap(FlexWrap.Wrap)) {
                Row(Modifier.gap(0.5.cssRem), verticalAlignment = Alignment.CenterVertically) {
                    SpanText("📅", Modifier.fontSize(1.2.cssRem))
                    SpanText(formatDate(event.date), Modifier.fontSize(0.95.cssRem).opacity(0.8))
                }
                if (!event.time.isNullOrEmpty()) {
                    Row(Modifier.gap(0.5.cssRem), verticalAlignment = Alignment.CenterVertically) {
                        SpanText("🕐", Modifier.fontSize(1.2.cssRem))
                        SpanText(event.time, Modifier.fontSize(0.95.cssRem).opacity(0.8))
                    }
                }
            }

            // Venue
            if (!event.venue.isNullOrEmpty()) {
                Row(Modifier.gap(0.5.cssRem), verticalAlignment = Alignment.CenterVertically) {
                    SpanText("📍", Modifier.fontSize(1.2.cssRem))
                    SpanText(event.venue, Modifier.fontSize(0.95.cssRem).opacity(0.8))
                }
            }

            // Description
            P(attrs = Modifier.fontSize(1.cssRem).lineHeight(1.6).opacity(0.85).margin(topBottom = 0.5.cssRem).toAttrs()) {
                Text(event.description)
            }

            // Action Link
            Div(
                Modifier
                    .margin(top = 0.5.cssRem)
                    .color(ColorMode.current.toSitePalette().brand.primary)
                    .fontWeightMedium()
                    .cursorPointer()
                    .toAttrs()
            ) {
                SpanText("Learn More →")
            }
        }
    }
}

private fun getCategoryColor(category: String): CSSColorValue {
    return when (category.lowercase()) {
        "technical" -> rgba(59, 130, 246, 1.0)  // Blue
        "cultural" -> rgba(236, 72, 153, 1.0)   // Pink
        "sports" -> rgba(34, 197, 94, 1.0)      // Green
        "academic" -> rgba(168, 85, 247, 1.0)   // Purple
        else -> rgba(107, 114, 128, 1.0)         // Gray
    }
}

private fun formatDate(dateString: String): String {
    // Simple date formatting (in production, use a proper date library)
    return try {
        val parts = dateString.split("-")
        val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
        "${parts[2]} ${months[parts[1].toInt() - 1]} ${parts[0]}"
    } catch (_: Exception) {
        dateString
    }
}
