package edu.collage.deeksham.components.sections

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.WhiteSpace
import com.varabyte.kobweb.compose.foundation.layout.*
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.forms.TextInput
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.forms.ButtonVars
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.*
import edu.collage.deeksham.components.widgets.IconButton

// Dark navy background to match design
val FOOTER_DARK_BG = Color.rgb(31, 45, 61) // #1F2D3D
val FOOTER_TEXT_COLOR = Color.rgb(200, 205, 215) // Light gray text
val FOOTER_ACCENT = Color.rgb(110, 180, 160) // Teal/green accent

val FooterStyle = CssStyle.base {
    Modifier
        .padding(topBottom = 3.cssRem, leftRight = 4.cssRem)
        .backgroundColor(FOOTER_DARK_BG)
}

val FooterColumnsStyle = CssStyle.base {
    Modifier
        .display(DisplayStyle.Flex)
        .gap(4.cssRem)
        .flexWrap(FlexWrap.Wrap)
        .justifyContent(JustifyContent.SpaceBetween)
}

val FooterColumnStyle = CssStyle.base {
    Modifier
        .flex("1 1 20rem")
        .minWidth(15.cssRem)
}

@Composable
fun Footer(modifier: Modifier = Modifier) {
    Box(FooterStyle.toModifier().then(modifier)) {
        Column(Modifier.fillMaxWidth()) {
            // Main footer content
            Row(
                FooterColumnsStyle.toModifier(),
                verticalAlignment = Alignment.Top
            ) {
                // Branding / intro
                Column(FooterColumnStyle.toModifier().gap(1.5.cssRem)) {
                    Row(Modifier.align(Alignment.Start), verticalAlignment = Alignment.CenterVertically) {
                        Image("/kobweb-logo.png", "Deeksham Logo", Modifier.height(2.8.cssRem))
                        Column(Modifier.padding(left = 1.cssRem)) {
                            SpanText(
                                "Deeksham",
                                Modifier.fontSize(1.4.cssRem).fontWeight(FontWeight.Bold).color(Colors.White)
                            )
                            SpanText(
                                "College of Excellence",
                                Modifier.fontSize(0.85.cssRem).color(FOOTER_ACCENT)
                            )
                        }
                    }

                    SpanText(
                        "Empowering minds and shaping leaders since 1985. Join 10,000+ students on their journey to excellence.",
                        Modifier
                            .maxWidth(22.cssRem)
                            .whiteSpace(WhiteSpace.Normal)
                            .color(FOOTER_TEXT_COLOR)
                            .fontSize(0.95.cssRem)
                            .lineHeight(1.7)
                    )

                    // Social icons with dark background
                    Row(Modifier.gap(0.75.cssRem).padding(top = 1.5.cssRem)) {
                        IconButton(onClick = { /* open facebook */ }) {
                            Image("/icons/facebook.svg", "Facebook", Modifier.height(1.1.cssRem))
                        }
                        IconButton(onClick = { /* open twitter */ }) {
                            Image("/icons/twitter.svg", "Twitter", Modifier.height(1.1.cssRem))
                        }
                        IconButton(onClick = { /* open instagram */ }) {
                            Image("/icons/instagram.svg", "Instagram", Modifier.height(1.1.cssRem))
                        }
                        IconButton(onClick = { /* open linkedin */ }) {
                            Image("/icons/linkedin.svg", "LinkedIn", Modifier.height(1.1.cssRem))
                        }
                    }
                }

                // Quick Links
                Column(FooterColumnStyle.toModifier().gap(1.2.cssRem)) {
                    SpanText(
                        "Quick Links",
                        Modifier.fontSize(1.1.cssRem).fontWeight(FontWeight.SemiBold).color(Colors.White)
                    )
                    FooterLink("/about", "About Us")
                    FooterLink("/events", "Events")
                    FooterLink("/admissions", "Admissions")
                    FooterLink("/research", "Research")
                    FooterLink("/campus-life", "Campus Life")
                    FooterLink("/placements", "Placements")
                }

                // Resources
                Column(FooterColumnStyle.toModifier().gap(1.2.cssRem)) {
                    SpanText(
                        "Resources",
                        Modifier.fontSize(1.1.cssRem).fontWeight(FontWeight.SemiBold).color(Colors.White)
                    )
                    FooterLink("/student-portal", "Student Portal")
                    FooterLink("/faculty", "Faculty Directory")
                    FooterLink("/library", "Library")
                    FooterLink("/elearning", "E-Learning")
                    FooterLink("/examination", "Examination")
                    FooterLink("/downloads", "Downloads")
                }

                // Newsletter
                Column(FooterColumnStyle.toModifier().gap(1.2.cssRem)) {
                    SpanText(
                        "Stay Updated",
                        Modifier.fontSize(1.1.cssRem).fontWeight(FontWeight.SemiBold).color(Colors.White)
                    )
                    SpanText(
                        "Subscribe to our newsletter for the latest news and updates.",
                        Modifier.fontSize(0.95.cssRem).color(FOOTER_TEXT_COLOR).lineHeight(1.5)
                    )

                    var email by remember { mutableStateOf("") }
                    val isValid by remember(email) { mutableStateOf(email.contains("@") && email.contains(".")) }

                    Row(Modifier.gap(0.5.cssRem).padding(top = 0.8.cssRem), verticalAlignment = Alignment.CenterVertically) {
                        TextInput(
                            text = email,
                            onTextChange = { email = it },
                            modifier = Modifier
                                .width(17.cssRem)
                                .padding(0.65.cssRem)
                                .borderRadius(8.px)
                        )

                        Button(
                            onClick = { if (isValid) println("Subscribe: $email") },
                            Modifier
                                .setVariable(ButtonVars.FontSize, 0.9.em)
                                .backgroundColor(FOOTER_ACCENT)
                                .padding(leftRight = 1.2.cssRem, topBottom = 0.65.cssRem)
                                .borderRadius(8.px)
                                .opacity(if (isValid) 1.0 else 0.5)
                        ) {
                            SpanText("Subscribe", Modifier.color(Colors.White).fontSize(0.95.cssRem))
                        }
                    }
                }
            }

            // Divider
            Box(
                Modifier
                    .fillMaxWidth()
                    .margin(topBottom = 2.cssRem)
                    .borderTop(1.px, LineStyle.Solid, Color.rgb(80, 100, 130))
            )

            // Bottom copyright row
            Row(
                Modifier
                    .fillMaxWidth()
                    .display(DisplayStyle.Flex)
                    .justifyContent(JustifyContent.SpaceBetween)
                    .flexWrap(FlexWrap.Wrap)
                    .gap(1.5.cssRem)
                    .padding(bottom = 0.5.cssRem),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    "© 2025 Deeksham College. All rights reserved.",
                    Modifier.color(FOOTER_TEXT_COLOR).fontSize(0.9.cssRem)
                )

                Row(Modifier.gap(1.5.cssRem)) {
                    FooterLink("/privacy", "Privacy Policy")
                    FooterLink("/terms", "Terms of Service")
                    FooterLink("/sitemap", "Sitemap")
                }
            }
        }
    }
}

@Composable
private fun FooterLink(path: String, text: String) {
    Link(
        path,
        text,
        variant = UncoloredLinkVariant,
        modifier = Modifier
            .fontSize(0.95.cssRem)
            .color(FOOTER_TEXT_COLOR)
            .lineHeight(1.6)
    )
}
