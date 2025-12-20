package edu.collage.deeksham.components.sections

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.css.WhiteSpace
import com.varabyte.kobweb.compose.foundation.layout.*
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.forms.TextInput
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.forms.ButtonVars
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

// Enhanced color palette
val FOOTER_DARK_BG = Color.rgb(15, 23, 42) // Darker slate background
val FOOTER_SECONDARY_BG = Color.rgb(30, 41, 59) // Slightly lighter for cards
val FOOTER_TEXT_PRIMARY = Color.rgb(248, 250, 252) // Almost white
val FOOTER_TEXT_SECONDARY = Color.rgb(148, 163, 184) // Muted gray
val FOOTER_ACCENT = Color.rgb(56, 189, 248) // Sky blue accent
val FOOTER_ACCENT_HOVER = Color.rgb(125, 211, 252) // Lighter sky blue
val FOOTER_GRADIENT_START = Color.rgb(59, 130, 246) // Blue
val FOOTER_GRADIENT_END = Color.rgb(147, 51, 234) // Purple

val FooterStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(FOOTER_DARK_BG)
            .padding(top = 4.cssRem, bottom = 2.cssRem, leftRight = 2.cssRem)
    }
    Breakpoint.MD {
        Modifier.padding(top = 5.cssRem, bottom = 2.cssRem, leftRight = 4.cssRem)
    }
}

val FooterContainerStyle = CssStyle.base {
    Modifier
        .maxWidth(1400.px)
        .fillMaxWidth()
}

val FooterGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(2.5.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
    }
    Breakpoint.SM {
        Modifier.gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.LG {
        Modifier.gridTemplateColumns {
            size(2.fr)
            size(1.fr)
            size(1.fr)
            size(1.5.fr)
        }
    }
}

val FooterLinkStyle = CssStyle {
    base {
        Modifier
            .fontSize(0.95.cssRem)
            .color(FOOTER_TEXT_SECONDARY)
            .textDecorationLine(TextDecorationLine.None)
            .transition(Transition.of("color", 200.ms), Transition.of("transform", 200.ms))
            .cursor(Cursor.Pointer)
    }
}

val SocialButtonStyle = CssStyle {
    base {
        Modifier
            .width(42.px)
            .height(42.px)
            .borderRadius(50.percent)
            .backgroundColor(FOOTER_SECONDARY_BG)
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("all", 200.ms))
    }
}

@Composable
fun Footer(modifier: Modifier = Modifier) {
    Box(
        FooterStyle.toModifier().then(modifier),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            FooterContainerStyle.toModifier(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top accent line
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(3.px)
                    .borderRadius(2.px)
                    .backgroundColor(FOOTER_ACCENT)
                    .margin(bottom = 3.cssRem)
            )

            // Main footer grid
            Div(FooterGridStyle.toModifier().toAttrs()) {
                // Brand Column
                BrandSection()

                // Quick Links Column
                LinksSection(
                    title = "Quick Links",
                    links = listOf(
                        "/about" to "About Us",
                        "/courses" to "Courses",
                        "/admissions" to "Admissions",
                        "/faculty" to "Faculty",
                        "/events" to "Events",
                        "/gallery" to "Gallery"
                    )
                )

                // Resources Column
                LinksSection(
                    title = "Resources",
                    links = listOf(
                        "/research" to "Research",
                        "/infrastructure" to "Infrastructure",
                        "/contact" to "Contact Us",
                        "#" to "Student Portal",
                        "#" to "E-Learning",
                        "#" to "Library"
                    )
                )

                // Newsletter & Contact Column
                ContactSection()
            }

            // Divider
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(1.px)
                    .margin(top = 3.cssRem, bottom = 2.cssRem)
                    .backgroundColor(Color.rgb(51, 65, 85))
            )

            // Bottom row
            BottomSection()
        }
    }
}

@Composable
private fun BrandSection() {
    Column(Modifier.gap(1.5.cssRem)) {
        // Logo and name
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Logo with glow effect
            Box(
                Modifier
                    .padding(0.5.cssRem)
                    .borderRadius(12.px)
                    .backgroundColor(FOOTER_SECONDARY_BG)
            ) {
                Image("/deeksham-logo.svg", "Deeksham Logo", Modifier.height(3.cssRem))
            }
            Column(Modifier.padding(left = 1.cssRem).gap(0.2.cssRem)) {
                SpanText(
                    "Deeksham",
                    Modifier
                        .fontSize(1.6.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(FOOTER_TEXT_PRIMARY)
                )
                SpanText(
                    "College of Excellence",
                    Modifier
                        .fontSize(0.85.cssRem)
                        .fontWeight(FontWeight.Medium)
                        .color(FOOTER_ACCENT)
                )
            }
        }

        // Description
        SpanText(
            "Empowering minds and shaping future leaders since 1985. Join our community of 10,000+ students on their journey to excellence and innovation.",
            Modifier
                .maxWidth(320.px)
                .whiteSpace(WhiteSpace.Normal)
                .color(FOOTER_TEXT_SECONDARY)
                .fontSize(0.9.cssRem)
                .lineHeight(1.7)
        )

        // Social icons
        Row(Modifier.gap(0.75.cssRem).padding(top = 0.5.cssRem)) {
            SocialIcon("facebook", "https://facebook.com")
            SocialIcon("twitter", "https://twitter.com")
            SocialIcon("instagram", "https://instagram.com")
            SocialIcon("linkedin", "https://linkedin.com")
            SocialIcon("youtube", "https://youtube.com")
        }

        // Accreditation badges
        Row(
            Modifier
                .gap(0.75.cssRem)
                .padding(top = 1.cssRem)
                .flexWrap(FlexWrap.Wrap)
        ) {
            AccreditationBadge("NAAC A+", "★")
            AccreditationBadge("ISO 9001", "✓")
            AccreditationBadge("AICTE", "▲")
        }
    }
}

@Composable
private fun SocialIcon(name: String, url: String) {
    var isHovered by remember { mutableStateOf(false) }

    val iconSymbol = when (name) {
        "facebook" -> "f"
        "twitter" -> "𝕏"
        "instagram" -> "📷"
        "linkedin" -> "in"
        "youtube" -> "▶"
        else -> "🔗"
    }

    Link(
        url,
        modifier = SocialButtonStyle.toModifier()
            .backgroundColor(if (isHovered) FOOTER_ACCENT else FOOTER_SECONDARY_BG)
            .transform { if (isHovered) translateY((-3).px) else translateY(0.px) }
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false }
            .textDecorationLine(TextDecorationLine.None)
    ) {
        SpanText(
            iconSymbol,
            Modifier
                .fontSize(1.1.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(if (isHovered) Colors.White else FOOTER_TEXT_PRIMARY)
                .transition(Transition.of("color", 200.ms))
        )
    }
}

@Composable
private fun AccreditationBadge(text: String, icon: String = "✓") {
    var isHovered by remember { mutableStateOf(false) }

    Box(
        Modifier
            .padding(topBottom = 0.6.cssRem, leftRight = 1.cssRem)
            .borderRadius(8.px)
            .backgroundColor(if (isHovered) FOOTER_ACCENT.copyf(alpha = 0.15f) else FOOTER_SECONDARY_BG)
            .border(
                width = 1.px,
                style = LineStyle.Solid,
                color = if (isHovered) FOOTER_ACCENT else Color.rgb(51, 65, 85)
            )
            .transition(Transition.of("all", 250.ms))
            .cursor(Cursor.Default)
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false },
        contentAlignment = Alignment.Center
    ) {
        Row(
            Modifier.gap(0.5.cssRem),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon/badge symbol
            Box(
                Modifier
                    .size(20.px)
                    .borderRadius(50.percent)
                    .backgroundColor(if (isHovered) FOOTER_ACCENT else Color.rgb(59, 130, 246))
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .transition(Transition.of("all", 250.ms))
            ) {
                SpanText(
                    icon,
                    Modifier
                        .fontSize(0.65.cssRem)
                        .color(Colors.White)
                        .fontWeight(FontWeight.Bold)
                )
            }
            SpanText(
                text,
                Modifier
                    .fontSize(0.8.cssRem)
                    .fontWeight(FontWeight.SemiBold)
                    .color(if (isHovered) FOOTER_ACCENT else FOOTER_TEXT_PRIMARY)
                    .transition(Transition.of("color", 250.ms))
            )
        }
    }
}

@Composable
private fun LinksSection(title: String, links: List<Pair<String, String>>) {
    Column(Modifier.gap(1.2.cssRem)) {
        // Section title with accent underline
        Column(Modifier.gap(0.5.cssRem)) {
            SpanText(
                title,
                Modifier
                    .fontSize(1.1.cssRem)
                    .fontWeight(FontWeight.SemiBold)
                    .color(FOOTER_TEXT_PRIMARY)
            )
            Box(
                Modifier
                    .width(40.px)
                    .height(2.px)
                    .borderRadius(1.px)
                    .backgroundColor(FOOTER_ACCENT)
            )
        }

        // Links
        Column(Modifier.gap(0.9.cssRem).padding(top = 0.5.cssRem)) {
            links.forEach { (path, text) ->
                FooterLinkItem(path, text)
            }
        }
    }
}

@Composable
private fun FooterLinkItem(path: String, text: String) {
    var isHovered by remember { mutableStateOf(false) }

    Row(
        Modifier
            .gap(0.5.cssRem)
            .cursor(Cursor.Pointer)
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Arrow indicator
        SpanText(
            "→",
            Modifier
                .fontSize(0.8.cssRem)
                .color(if (isHovered) FOOTER_ACCENT else Color.rgb(71, 85, 105))
                .transition(Transition.of("all", 200.ms))
                .transform { if (isHovered) translateX(3.px) else translateX(0.px) }
        )

        Link(
            path,
            text,
            variant = UncoloredLinkVariant,
            modifier = FooterLinkStyle.toModifier()
                .color(if (isHovered) FOOTER_ACCENT else FOOTER_TEXT_SECONDARY)
        )
    }
}

@Composable
private fun ContactSection() {
    Column(Modifier.gap(1.2.cssRem)) {
        // Section title
        Column(Modifier.gap(0.5.cssRem)) {
            SpanText(
                "Get In Touch",
                Modifier
                    .fontSize(1.1.cssRem)
                    .fontWeight(FontWeight.SemiBold)
                    .color(FOOTER_TEXT_PRIMARY)
            )
            Box(
                Modifier
                    .width(40.px)
                    .height(2.px)
                    .borderRadius(1.px)
                    .backgroundColor(FOOTER_ACCENT)
            )
        }

        // Contact info
        Column(Modifier.gap(1.cssRem).padding(top = 0.5.cssRem)) {
            ContactItem("📍", "123 College Road, Academic City, State - 123456")
            ContactItem("📞", "+91 1234 567 890")
            ContactItem("✉️", "info@deeksham.edu.in")
            ContactItem("🕐", "Mon - Sat: 9:00 AM - 5:00 PM")
        }

        // Newsletter subscription
        Column(Modifier.gap(0.8.cssRem).padding(top = 1.cssRem)) {
            SpanText(
                "Subscribe to Newsletter",
                Modifier
                    .fontSize(0.95.cssRem)
                    .fontWeight(FontWeight.Medium)
                    .color(FOOTER_TEXT_PRIMARY)
            )

            var email by remember { mutableStateOf("") }
            val isValid by remember(email) {
                derivedStateOf { email.contains("@") && email.contains(".") }
            }

            Row(Modifier.gap(0.5.cssRem), verticalAlignment = Alignment.CenterVertically) {
                TextInput(
                    text = email,
                    onTextChange = { email = it },
                    placeholder = "Enter your email",
                    modifier = Modifier
                        .width(180.px)
                        .padding(0.7.cssRem)
                        .borderRadius(8.px)
                        .backgroundColor(FOOTER_SECONDARY_BG)
                        .border(1.px, LineStyle.Solid, Color.rgb(51, 65, 85))
                        .color(FOOTER_TEXT_PRIMARY)
                )

                Button(
                    onClick = { if (isValid) println("Subscribe: $email") },
                    Modifier
                        .setVariable(ButtonVars.FontSize, 0.85.em)
                        .backgroundColor(if (isValid) FOOTER_ACCENT else Color.rgb(71, 85, 105))
                        .padding(leftRight = 1.cssRem, topBottom = 0.7.cssRem)
                        .borderRadius(8.px)
                        .cursor(if (isValid) Cursor.Pointer else Cursor.NotAllowed)
                        .transition(Transition.of("all", 200.ms))
                ) {
                    SpanText("→", Modifier.color(Colors.White).fontSize(1.cssRem))
                }
            }
        }
    }
}

@Composable
private fun ContactItem(icon: String, text: String) {
    Row(Modifier.gap(0.75.cssRem), verticalAlignment = Alignment.Top) {
        SpanText(icon, Modifier.fontSize(1.cssRem))
        SpanText(
            text,
            Modifier
                .fontSize(0.9.cssRem)
                .color(FOOTER_TEXT_SECONDARY)
                .lineHeight(1.5)
        )
    }
}

@Composable
private fun BottomSection() {
    Column(
        Modifier.fillMaxWidth().gap(1.5.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Bottom links
        Row(
            Modifier
                .gap(2.cssRem)
                .flexWrap(FlexWrap.Wrap)
                .justifyContent(JustifyContent.Center)
        ) {
            BottomLink("/privacy", "Privacy Policy")
            BottomLink("/terms", "Terms of Service")
            BottomLink("/sitemap", "Sitemap")
            BottomLink("/careers", "Careers")
            BottomLink("/faq", "FAQ")
        }

        // Copyright
        Column(
            Modifier.gap(0.5.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SpanText(
                "© 2025 Deeksham College of Excellence. All rights reserved.",
                Modifier
                    .color(FOOTER_TEXT_SECONDARY)
                    .fontSize(0.85.cssRem)
                    .textAlign(TextAlign.Center)
            )
            Row(Modifier.gap(0.5.cssRem)) {
                SpanText(
                    "Made with",
                    Modifier.color(FOOTER_TEXT_SECONDARY).fontSize(0.8.cssRem)
                )
                SpanText("❤️", Modifier.fontSize(0.8.cssRem))
                SpanText(
                    "in India",
                    Modifier.color(FOOTER_TEXT_SECONDARY).fontSize(0.8.cssRem)
                )
            }
        }
    }
}

@Composable
private fun BottomLink(path: String, text: String) {
    var isHovered by remember { mutableStateOf(false) }

    Link(
        path,
        text,
        variant = UncoloredLinkVariant,
        modifier = Modifier
            .fontSize(0.85.cssRem)
            .color(if (isHovered) FOOTER_ACCENT else FOOTER_TEXT_SECONDARY)
            .textDecorationLine(TextDecorationLine.None)
            .transition(Transition.of("color", 200.ms))
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false }
    )
}
