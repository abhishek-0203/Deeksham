package edu.collage.deeksham.pages

import androidx.compose.runtime.Composable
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
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.utils.*
import edu.collage.deeksham.components.modern.SimpleCard

val AboutSectionStyle = CssStyle.base {
    Modifier
        .fillMaxWidth()
        .padding(topBottom = 3.cssRem)
        .margin(leftRight = 0.px)
}

val VisionMissionStyle = CssStyle {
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

val CardStyle = CssStyle.base {
    Modifier
        .padding(2.cssRem)
        .borderRadius(12.px)
        .cardShadow()
}

@InitRoute
fun initAboutPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("About Us"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun AboutPage() {
    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(500.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(99, 102, 241),
                        to = rgb(139, 92, 246)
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
                        "🎓",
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
                    Text("About Deeksham College")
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
                    Text("A beacon of excellence since 2008, nurturing minds and shaping future leaders through innovative education and holistic development")
                }

                // Stats Row
                Row(
                    Modifier
                        .gap(3.cssRem)
                        .margin(top = 2.cssRem)
                        .flexWrap(FlexWrap.Wrap)
                        .justifyContent(JustifyContent.Center)
                ) {
                    StatItem("15+", "Years of Excellence")
                    StatItem("10,000+", "Alumni Worldwide")
                    StatItem("50+", "Programs Offered")
                }
            }
        }

        // Who We Are Section - Enhanced with Card Layout
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem, leftRight = 2.cssRem).backgroundColor(rgb(249, 250, 251)).toAttrs()) {
            Div(Modifier.fillMaxWidth().maxWidth(1200.px).toAttrs {
                style {
                    property("margin-left", "auto")
                    property("margin-right", "auto")
                }
            }) {
                Column(
                    Modifier.fillMaxWidth().gap(3.cssRem),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                // Section Header
                Column(Modifier.gap(1.cssRem).textAlign(TextAlign.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(3.cssRem)
                        .fontWeight(800)
                        .color(rgb(17, 24, 39))
                        .margin(0.px)
                        .toAttrs()
                    ) {
                        Text("Who We Are")
                    }
                    Div(Modifier
                        .width(80.px)
                        .height(4.px)
                        .borderRadius(2.px)
                        .backgroundColor(rgb(99, 102, 241))
                        .toAttrs()
                    ) {}
                }

                // Content Card
                SimpleCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.gap(2.cssRem)) {
                        Row(Modifier.gap(1.5.cssRem).flexWrap(FlexWrap.Wrap)) {
                            // Icon
                            Box(
                                Modifier
                                    .size(80.px)
                                    .borderRadius(16.px)
                                    .backgroundColor(rgba(99, 102, 241, 0.1))
                                    .display(DisplayStyle.Flex)
                                    .alignItems(AlignItems.Center)
                                    .justifyContent(JustifyContent.Center)
                            ) {
                                SpanText("🏛️", Modifier.fontSize(3.cssRem))
                            }

                            Column(Modifier.gap(1.5.cssRem).flex(1).minWidth(300.px)) {
                                P(attrs = Modifier.fontSize(1.2.cssRem).lineHeight(1.8).margin(0.px).color(rgb(55, 65, 81)).toAttrs()) {
                                    Text(
                                        "Deeksham College stands as a premier educational institution dedicated to transforming lives through exceptional learning experiences. " +
                                        "Since our establishment in 2008, we have been at the forefront of academic innovation, combining traditional wisdom with contemporary pedagogical approaches."
                                    )
                                }
                                P(attrs = Modifier.fontSize(1.2.cssRem).lineHeight(1.8).margin(0.px).color(rgb(55, 65, 81)).toAttrs()) {
                                    Text(
                                        "Our state-of-the-art infrastructure, distinguished faculty, and student-centric philosophy create an ecosystem where curiosity thrives, " +
                                        "talents flourish, and dreams take flight. We are committed to nurturing not just academicians, but well-rounded individuals equipped to lead and inspire."
                                    )
                                }
                            }
                        }

                        // Highlight Features
                        Row(Modifier.gap(2.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.SpaceAround).margin(top = 1.cssRem)) {
                            FeatureHighlight("🎯", "Student-Centric", "Personalized learning approaches")
                            FeatureHighlight("🏗️", "World-Class", "State-of-the-art facilities")
                            FeatureHighlight("👨‍🏫", "Expert Faculty", "Industry-experienced mentors")
                            FeatureHighlight("🌍", "Global Outlook", "International partnerships")
                        }

                        P(attrs = Modifier.fontSize(1.2.cssRem).lineHeight(1.8).margin(top = 1.cssRem).color(rgb(55, 65, 81)).toAttrs()) {
                            Text(
                                "We offer an extensive portfolio of undergraduate and postgraduate programs spanning diverse disciplines—from engineering and management " +
                                "to humanities and sciences. Each program is meticulously designed to align with industry demands, ensuring our graduates are not just " +
                                "job-ready but future-ready, capable of navigating and shaping an ever-evolving global landscape."
                            )
                        }
                    }
                }
            }
            }
        }

        // Vision & Mission Section - Enhanced with Modern Cards
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem, leftRight = 2.cssRem).backgroundColor(Colors.White).toAttrs()) {
            Div(Modifier.fillMaxWidth().maxWidth(1200.px).toAttrs {
                style {
                    property("margin-left", "auto")
                    property("margin-right", "auto")
                }
            }) {
                Column(
                    Modifier.fillMaxWidth().gap(3.cssRem),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                // Section Header
                Column(Modifier.gap(1.cssRem).textAlign(TextAlign.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(3.cssRem)
                        .fontWeight(800)
                        .color(rgb(17, 24, 39))
                        .margin(0.px)
                        .toAttrs()
                    ) {
                        Text("Vision & Mission")
                    }
                    Div(Modifier
                        .width(80.px)
                        .height(4.px)
                        .borderRadius(2.px)
                        .backgroundColor(rgb(99, 102, 241))
                        .toAttrs()
                    ) {}
                    P(attrs = Modifier
                        .fontSize(1.2.cssRem)
                        .color(rgb(107, 114, 128))
                        .margin(top = 1.cssRem)
                        .toAttrs()
                    ) {
                        Text("Guiding principles that drive our commitment to excellence")
                    }
                }

                // Vision & Mission Cards
                Div(VisionMissionStyle.toModifier().toAttrs()) {
                    // Vision Card
                    SimpleCard(Modifier.minHeight(280.px)) {
                        Column(Modifier.gap(2.cssRem)) {
                            // Icon Header
                            Row(Modifier.gap(1.5.cssRem).alignItems(AlignItems.Center)) {
                                Box(
                                    Modifier
                                        .size(70.px)
                                        .borderRadius(50.percent)
                                        .backgroundImage(
                                            linearGradient(
                                                dir = LinearGradient.Direction.ToBottomRight,
                                                from = rgb(99, 102, 241),
                                                to = rgb(139, 92, 246)
                                            )
                                        )
                                        .display(DisplayStyle.Flex)
                                        .alignItems(AlignItems.Center)
                                        .justifyContent(JustifyContent.Center)
                                        .boxShadow(0.px, 4.px, 12.px, 0.px, rgba(99, 102, 241, 0.3))
                                ) {
                                    SpanText("🔭", Modifier.fontSize(2.5.cssRem))
                                }

                                H3(attrs = Modifier
                                    .fontSize(2.2.cssRem)
                                    .fontWeight(700)
                                    .color(rgb(99, 102, 241))
                                    .margin(0.px)
                                    .toAttrs()
                                ) {
                                    Text("Our Vision")
                                }
                            }

                            P(attrs = Modifier.fontSize(1.2.cssRem).lineHeight(1.8).color(rgb(55, 65, 81)).margin(0.px).toAttrs()) {
                                Text(
                                    "To emerge as a globally recognized beacon of academic excellence and groundbreaking research, " +
                                    "empowering students with knowledge, skills, and values to become visionary leaders, " +
                                    "innovative thinkers, and responsible global citizens who drive positive change in society."
                                )
                            }
                        }
                    }

                    // Mission Card
                    SimpleCard(Modifier.minHeight(280.px)) {
                        Column(Modifier.gap(2.cssRem)) {
                            // Icon Header
                            Row(Modifier.gap(1.5.cssRem).alignItems(AlignItems.Center)) {
                                Box(
                                    Modifier
                                        .size(70.px)
                                        .borderRadius(50.percent)
                                        .backgroundImage(
                                            linearGradient(
                                                dir = LinearGradient.Direction.ToBottomRight,
                                                from = rgb(16, 185, 129),
                                                to = rgb(5, 150, 105)
                                            )
                                        )
                                        .display(DisplayStyle.Flex)
                                        .alignItems(AlignItems.Center)
                                        .justifyContent(JustifyContent.Center)
                                        .boxShadow(0.px, 4.px, 12.px, 0.px, rgba(16, 185, 129, 0.3))
                                ) {
                                    SpanText("🎯", Modifier.fontSize(2.5.cssRem))
                                }

                                H3(attrs = Modifier
                                    .fontSize(2.2.cssRem)
                                    .fontWeight(700)
                                    .color(rgb(16, 185, 129))
                                    .margin(0.px)
                                    .toAttrs()
                                ) {
                                    Text("Our Mission")
                                }
                            }

                            P(attrs = Modifier.fontSize(1.2.cssRem).lineHeight(1.8).color(rgb(55, 65, 81)).margin(0.px).toAttrs()) {
                                Text(
                                    "To deliver transformative education of the highest caliber, foster a culture of innovation and critical thinking, " +
                                    "and nurture holistic development through dynamic, inclusive, and technology-enabled learning environments " +
                                    "that prepare students to excel in their chosen fields and contribute meaningfully to the global community."
                                )
                            }
                        }
                    }
                }
            }
            }
        }
    }
}

@Composable
private fun ValueCard(icon: String, title: String, description: String) {
    Div(CardStyle.toModifier().toAttrs()) {
        Column(
            Modifier.gap(0.8.cssRem).textCenter(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SpanText(icon, Modifier.fontSize(2.5.cssRem))
            H3(attrs = Modifier.fontSize(1.3.cssRem).margin(0.px).toAttrs()) {
                Text(title)
            }
            P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.8).margin(0.px).toAttrs()) {
                Text(description)
            }
        }
    }
}

@Composable
private fun AchievementItem(icon: String, text: String) {
    Row(Modifier.gap(1.cssRem).padding(0.5.cssRem), verticalAlignment = Alignment.CenterVertically) {
        SpanText(icon, Modifier.fontSize(1.8.cssRem))
        P(attrs = Modifier.fontSize(1.1.cssRem).margin(0.px).toAttrs()) {
            Text(text)
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(
        Modifier.textAlign(TextAlign.Center).gap(0.5.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            value,
            Modifier
                .fontSize(2.5.cssRem)
                .fontWeight(900)
                .color(Colors.White)
        )
        SpanText(
            label,
            Modifier
                .fontSize(1.cssRem)
                .color(Colors.White.copyf(alpha = 0.9f))
                .fontWeight(600)
        )
    }
}

@Composable
private fun FeatureHighlight(icon: String, title: String, subtitle: String) {
    Column(
        Modifier.minWidth(150.px).gap(0.5.cssRem).textAlign(TextAlign.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(icon, Modifier.fontSize(2.5.cssRem))
        SpanText(
            title,
            Modifier
                .fontSize(1.1.cssRem)
                .fontWeight(700)
                .color(rgb(17, 24, 39))
        )
        SpanText(
            subtitle,
            Modifier
                .fontSize(0.9.cssRem)
                .color(rgb(107, 114, 128))
        )
    }
}

