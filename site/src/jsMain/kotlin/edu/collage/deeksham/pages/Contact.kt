package edu.collage.deeksham.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.css.functions.radialGradient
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
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.components.ui.*
import edu.collage.deeksham.theme.*
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@InitRoute
fun initContact(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Contact"))
}

@Page(routeOverride = "/contact")
@Layout(".components.layouts.PageLayout")
@Composable
fun ContactPage() {
    Column(Modifier.fillMaxWidth()) {
        // Enhanced Hero Section with custom styling
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(400.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = ColorTheme.primaryBlue,
                        to = rgb(139, 92, 246)
                    )
                )
                .position(Position.Relative)
        ) {
            // Decorative background pattern
            Box(
                Modifier
                    .fillMaxSize()
                    .opacity(0.1)
                    .backgroundImage(
                        radialGradient(
                            from = Colors.White,
                            to = Colors.Transparent
                        )
                    )
            )

            // Content
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
                    .gap(1.5.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon with animation effect
                Box(
                    Modifier
                        .size(100.px)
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
                        "📞",
                        Modifier.fontSize(3.5.cssRem)
                    )
                }

                SpanText(
                    "Get In Touch",
                    Modifier
                        .fontSize(3.5.cssRem)
                        .fontWeight(900)
                        .color(Colors.White)
                        .textAlign(TextAlign.Center)
                        .letterSpacing((-0.02).cssRem)
                )

                SpanText(
                    "Have questions? We're here to help. Reach out and let's start a conversation.",
                    Modifier
                        .fontSize(1.25.cssRem)
                        .color(Colors.White.copyf(alpha = 0.95f))
                        .textAlign(TextAlign.Center)
                        .maxWidth(700.px)
                        .lineHeight(1.6)
                )



            }
        }

        // Contact Info Cards - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem)
            .backgroundColor(ColorMode.current.background()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(Modifier.gap(2.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center)) {
                    ContactInfoCard(
                        "📍",
                        "Visit Us",
                        "Deeksham College, Education City\nKnowledge Park, India - 123456",
                        ColorTheme.primaryBlue
                    )
                    ContactInfoCard(
                        "📧",
                        "Email Us",
                        "info@deeksham.edu.in\nadmissions@deeksham.edu.in",
                        Colors.IndianRed

                    )
                    ContactInfoCard(
                        "📞",
                        "Call Us",
                        "+91 123 456 7890\n+91 987 654 3210",
                        ColorTheme.accentOrange
                    )
                }
            }
        }

        // Contact Form Section - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem).backgroundColor(ColorMode.current.surface()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().padding(leftRight = 2.cssRem).gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(Modifier.gap(1.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    SpanText(
                        "Send Us a Message",
                        Modifier
                            .fontSize(2.5.cssRem)
                            .fontWeight(800)
                            .color(ColorMode.current.textPrimary())
                            .textAlign(TextAlign.Center)
                    )
                    SpanText(
                        "Fill out the form below and we'll get back to you within 24 hours",
                        Modifier
                            .fontSize(1.125.cssRem)
                            .color(ColorMode.current.textSecondary())
                            .textAlign(TextAlign.Center)
                            .maxWidth(600.px)
                    )
                }

                ModernContactForm()
            }
        }

        // Office Hours - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 4.cssRem).backgroundColor(ColorMode.current.background()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(2.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SpanText(
                    "🕐 Office Hours",
                    Modifier
                        .fontSize(2.cssRem)
                        .fontWeight(800)
                        .color(ColorMode.current.textPrimary())
                )

                ModernCard(Modifier.fillMaxWidth().maxWidth(600.px)) {
                    Column(Modifier.gap(1.cssRem)) {
                        OfficeHourRow("Monday - Friday", "9:00 AM - 5:00 PM")
                        OfficeHourRow("Saturday", "9:00 AM - 1:00 PM")
                        OfficeHourRow("Sunday", "Closed")
                    }
                }

                CTAButton("View on Google Maps", { window.open("https://maps.google.com/?q=Deeksham%20College") }, size = ButtonSize.MEDIUM)
            }
        }
    }
}

@Composable
private fun ContactInfoCard(icon: String, title: String, info: String, accentColor: CSSColorValue) {
    ModernCard(
        Modifier.minWidth(280.px).maxWidth(350.px)
    ) {
        Column(Modifier.gap(1.5.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
            Div(
                Modifier
                    .width(90.px)
                    .height(90.px)
                    .borderRadius(50.percent)
                    .backgroundColor(accentColor)
                    .opacity(0.80)
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .fontSize(3.cssRem)
                    .boxShadow(
                        offsetX = 0.px,
                        offsetY = 8.px,
                        blurRadius = 24.px,
                        spreadRadius = 0.px,
                        color = rgba(0, 0, 0, 0.1)
                    )
                    .toAttrs()
            ) {
                SpanText(icon)
            }

            SpanText(
                title,
                Modifier
                    .fontSize(1.5.cssRem)
                    .fontWeight(700)
                    .color(ColorMode.current.textPrimary())
            )

            SpanText(
                info,
                Modifier
                    .fontSize(1.cssRem)
                    .color(ColorMode.current.textSecondary())
                    .lineHeight(1.8)
                    .textAlign(TextAlign.Center)
            )
        }
    }
}

@Composable
private fun ModernContactForm() {
    val borderColor: CSSColorValue = ColorMode.current.border()
    val bgColor: CSSColorValue = ColorMode.current.background()
    val textColor: CSSColorValue = when (ColorMode.current) {
        ColorMode.LIGHT -> rgba(0, 0, 0, 1.0)
        ColorMode.DARK -> rgba(255, 255, 255, 1.0)
    }

    ModernCard(Modifier.fillMaxWidth().maxWidth(900.px)) {
        Column(Modifier.gap(2.cssRem)) {
            // Name and Email Row - side by side on desktop
            Row(Modifier.fillMaxWidth().gap(1.5.cssRem).flexWrap(FlexWrap.Wrap)) {
                // Name Field
                Column(Modifier.gap(0.5.cssRem).flex(1).minWidth(250.px)) {
                    SpanText(
                        "Full Name *",
                        Modifier
                            .fontSize(1.cssRem)
                            .fontWeight(600)
                            .color(textColor)
                    )
                    Input(
                        type = InputType.Text,
                        attrs = {
                            style {
                                width(100.percent)
                                padding(1.cssRem)
                                borderRadius(12.px)
                                border(2.px, LineStyle.Solid, borderColor)
                                fontSize(1.cssRem)
                                backgroundColor(bgColor)
                                color(textColor)
                                property("transition", "all 0.3s ease")
                            }
                            attr("placeholder", "Enter your full name")
                        }
                    )
                }

                // Email Field
                Column(Modifier.gap(0.5.cssRem).flex(1).minWidth(250.px)) {
                    SpanText(
                        "Email Address *",
                        Modifier
                            .fontSize(1.cssRem)
                            .fontWeight(600)
                            .color(textColor)
                    )
                    Input(
                        type = InputType.Email,
                        attrs = {
                            style {
                                width(100.percent)
                                padding(1.cssRem)
                                borderRadius(12.px)
                                border(2.px, LineStyle.Solid, borderColor)
                                fontSize(1.cssRem)
                                backgroundColor(bgColor)
                                color(textColor)
                                property("transition", "all 0.3s ease")
                            }
                            attr("placeholder", "your.email@example.com")
                        }
                    )
                }
            }

            // Phone Field
            Column(Modifier.gap(0.5.cssRem).fillMaxWidth()) {
                SpanText(
                    "Phone Number",
                    Modifier
                        .fontSize(1.cssRem)
                        .fontWeight(600)
                        .color(textColor)
                )
                Input(
                    type = InputType.Tel,
                    attrs = {
                        style {
                            width(100.percent)
                            padding(1.cssRem)
                            borderRadius(12.px)
                            border(2.px, LineStyle.Solid, borderColor)
                            fontSize(1.cssRem)
                            backgroundColor(bgColor)
                            color(textColor)
                            property("transition", "all 0.3s ease")
                        }
                        attr("placeholder", "+91 98765 43210")
                    }
                )
            }

            // Message Field
            Column(Modifier.gap(0.5.cssRem).fillMaxWidth()) {
                SpanText(
                    "Message *",
                    Modifier
                        .fontSize(1.cssRem)
                        .fontWeight(600)
                        .color(textColor)
                )
                TextArea(attrs = {
                    style {
                        width(100.percent)
                        padding(1.cssRem)
                        borderRadius(12.px)
                        border(2.px, LineStyle.Solid, borderColor)
                        fontSize(1.cssRem)
                        backgroundColor(bgColor)
                        color(textColor)
                        minHeight(180.px)
                        property("resize", "vertical")
                        property("transition", "all 0.3s ease")
                        property("font-family", "inherit")
                    }
                    attr("placeholder", "Tell us what you need help with...")
                })
            }

            Row(Modifier.fillMaxWidth().justifyContent(JustifyContent.SpaceBetween).alignItems(AlignItems.Center).flexWrap(FlexWrap.Wrap).gap(1.cssRem)) {
                SpanText(
                    "* Required fields",
                    Modifier
                        .fontSize(0.875.cssRem)
                        .color(ColorMode.current.textSecondary())
                )
                CTAButton("Send Message", {}, primary = true, size = ButtonSize.LARGE)
            }
        }
    }
}

@Composable
private fun OfficeHourRow(day: String, hours: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(1.cssRem)
            .justifyContent(JustifyContent.SpaceBetween)
            .borderRadius(8.px)
            .backgroundColor(ColorMode.current.surfaceElevated()),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(
            day,
            Modifier
                .fontSize(1.cssRem)
                .fontWeight(600)
                .color(ColorMode.current.textPrimary())
        )
        SpanText(
            hours,
            Modifier
                .fontSize(1.cssRem)
                .color(ColorMode.current.textSecondary())
        )
    }
}
