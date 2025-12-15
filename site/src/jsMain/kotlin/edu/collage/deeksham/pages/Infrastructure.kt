package edu.collage.deeksham.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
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
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.toSitePalette
import edu.collage.deeksham.utils.*

val InfraGridStyle = CssStyle {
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
fun initInfrastructurePage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Infrastructure"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun InfrastructurePage() {
    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(500.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(220, 38, 38),
                        to = rgb(239, 68, 68)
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
                        "🏛️",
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
                    Text("Infrastructure")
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
                    Text("World-class facilities for holistic development and excellence in every aspect of campus life")
                }
            }
        }

        // Main Content edge-to-edge
        Div(
            Modifier
                .fillMaxWidth()
                .padding(topBottom = 3.cssRem)
                // removed maxWidth and side margin
                .toAttrs()
        ) {
            Column(Modifier.gap(3.cssRem)) {
                // Infrastructure Grid
                Div(InfraGridStyle.toModifier().toAttrs()) {
                    InfrastructureCard(
                        "🏫",
                        "Academic Blocks",
                        "Spacious, well-ventilated classrooms equipped with modern teaching aids, projectors, and smart boards.",
                        listOf(
                            "40+ fully air-conditioned classrooms",
                            "Digital podiums and audio systems",
                            "Comfortable seating arrangements",
                            "Natural lighting and ventilation"
                        )
                    )

                    InfrastructureCard(
                        "🔬",
                        "State-of-the-Art Laboratories",
                        "Cutting-edge labs with latest equipment for practical learning and research.",
                        listOf(
                            "Computer labs with 500+ systems",
                            "Electronics & Communication labs",
                            "Mechanical workshop",
                            "Chemistry & Physics labs",
                            "Language lab with audio-visual facilities"
                        )
                    )

                    InfrastructureCard(
                        "📚",
                        "Central Library",
                        "A treasure trove of knowledge with extensive collection of books, journals, and digital resources.",
                        listOf(
                            "50,000+ books and reference materials",
                            "1000+ national & international journals",
                            "Digital library with e-books & e-journals",
                            "Reading halls with 500+ seating capacity",
                            "24x7 access for research scholars"
                        )
                    )

                    InfrastructureCard(
                        "🏃",
                        "Sports Complex",
                        "Comprehensive sports facilities promoting physical fitness and sportsmanship.",
                        listOf(
                            "Multi-purpose indoor stadium",
                            "Outdoor cricket & football grounds",
                            "Basketball & volleyball courts",
                            "Table tennis & badminton facilities",
                            "Modern gymnasium with equipment"
                        )
                    )

                    InfrastructureCard(
                        "🏨",
                        "Hostel Facilities",
                        "Comfortable and secure accommodation with all modern amenities.",
                        listOf(
                            "Separate hostels for boys and girls",
                            "Wi-Fi enabled rooms",
                            "Hygienic mess with nutritious food",
                            "24x7 security and medical facilities",
                            "Recreation rooms and common areas"
                        )
                    )

                    InfrastructureCard(
                        "🍽️",
                        "Cafeteria",
                        "Multiple dining options serving healthy and delicious meals.",
                        listOf(
                            "Spacious seating for 500+ students",
                            "Variety of cuisines",
                            "Hygienic food preparation",
                            "Affordable pricing",
                            "Special dietary options available"
                        )
                    )

                    InfrastructureCard(
                        "🚌",
                        "Transportation",
                        "Well-maintained fleet of buses for safe and comfortable commute.",
                        listOf(
                            "30+ buses covering major routes",
                            "GPS-enabled tracking",
                            "Experienced and trained drivers",
                            "Regular maintenance and safety checks",
                            "Affordable transportation fees"
                        )
                    )

                    InfrastructureCard(
                        "🏥",
                        "Medical Center",
                        "On-campus health center with qualified medical professionals.",
                        listOf(
                            "Full-time medical officer",
                            "First-aid and emergency care",
                            "Regular health check-ups",
                            "Ambulance service",
                            "Tie-ups with nearby hospitals"
                        )
                    )

                    InfrastructureCard(
                        "🎭",
                        "Auditorium",
                        "Modern auditorium for events, seminars, and cultural activities.",
                        listOf(
                            "Seating capacity: 1000+",
                            "Advanced audio-visual systems",
                            "Air-conditioned with modern lighting",
                            "Stage with professional equipment",
                            "Conference and seminar facilities"
                        )
                    )

                    InfrastructureCard(
                        "💻",
                        "IT Infrastructure",
                        "Robust IT infrastructure supporting digital learning and research.",
                        listOf(
                            "High-speed internet (1 Gbps)",
                            "Campus-wide Wi-Fi coverage",
                            "Cloud storage facilities",
                            "Learning Management System (LMS)",
                            "24x7 IT support"
                        )
                    )

                    InfrastructureCard(
                        "🔒",
                        "Security",
                        "Round-the-clock security ensuring a safe campus environment.",
                        listOf(
                            "24x7 security personnel",
                            "CCTV surveillance across campus",
                            "Biometric access control",
                            "Visitor management system",
                            "Emergency response team"
                        )
                    )

                    InfrastructureCard(
                        "🌳",
                        "Green Campus",
                        "Eco-friendly campus with lush greenery and sustainable practices.",
                        listOf(
                            "Well-maintained gardens and lawns",
                            "Tree plantation drives",
                            "Rainwater harvesting system",
                            "Solar power installations",
                            "Waste management and recycling"
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun InfrastructureCard(icon: String, title: String, description: String, features: List<String>) {
    Div(
        Modifier
            .padding(2.cssRem)
            .borderRadius(12.px)
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cardShadow()
            .toAttrs()
    ) {
        Column(Modifier.gap(1.5.cssRem)) {
            // Icon - Enhanced with better visibility
            Div(
                Modifier
                    .width(90.px)
                    .height(90.px)
                    .borderRadius(15.px)
                    .backgroundColor(rgba(66, 135, 245, 1.0))
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .fontSize(3.5.cssRem)
                    .boxShadow(
                        offsetX = 0.px,
                        offsetY = 4.px,
                        blurRadius = 15.px,
                        color = rgba(66, 135, 245, 0.3)
                    )
                    .toAttrs()
            ) {
                Text(icon)
            }

            // Title
            H3(attrs = Modifier
                .fontSize(1.5.cssRem)
                .margin(0.px)
                .fontWeight(700)
                .color(ColorMode.current.toSitePalette().brand.primary)
                .toAttrs()
            ) {
                Text(title)
            }

            // Description
            P(attrs = Modifier
                .fontSize(1.cssRem)
                .opacity(0.8)
                .lineHeight(1.6)
                .margin(topBottom = 0.5.cssRem)
                .toAttrs()
            ) {
                Text(description)
            }

            // Features List
            Ul(attrs = Modifier
                .fontSize(0.95.cssRem)
                .lineHeight(1.8)
                .padding(left = 1.5.cssRem)
                .margin(topBottom = 0.px)
                .toAttrs()
            ) {
                features.forEach { feature ->
                    Li { Text(feature) }
                }
            }
        }
    }
}
