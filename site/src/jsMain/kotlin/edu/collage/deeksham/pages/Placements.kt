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
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.components.ui.*
import edu.collage.deeksham.theme.*
import edu.collage.deeksham.utils.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@InitRoute
fun initPlacements(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Placements"))
}

@Page(routeOverride = "/placements")
@Layout(".components.layouts.PageLayout")
@Composable
fun PlacementsPage() {
    val ctx = rememberPageContext()

    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section with Stats
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(600.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(16, 185, 129),
                        to = rgb(5, 150, 105)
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

            // Content with Stats
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
                    .gap(3.cssRem)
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
                        "🎯",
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
                    Text("Placements & Careers")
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
                    Text("Building careers, creating futures. Connect with top companies and launch your dream career with our industry-leading placement support")
                }

                // Stats integrated into hero
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .gap(2.cssRem)
                        .flexWrap(FlexWrap.Wrap)
                        .justifyContent(JustifyContent.Center)
                        .margin(top = 2.cssRem),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PlacementStat("95%", "Placement Rate", "💼")
                    PlacementStat("₹12 LPA", "Average Package", "💰")
                    PlacementStat("₹28 LPA", "Highest Package", "🚀")
                    PlacementStat("500+", "Companies Hiring", "🏢")
                }
            }
        }

        // Top Recruiters - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem).backgroundColor(ColorMode.current.background()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(Modifier.gap(1.cssRem).textCenter()) {
                    SpanText(
                        "Top Recruiters",
                        Modifier
                            .fontSize(3.cssRem)
                            .fontWeight(800)
                            .color(ColorMode.current.textPrimary())
                    )
                    SpanText(
                        "Industry leaders trust our talent",
                        Modifier
                            .fontSize(1.25.cssRem)
                            .color(ColorMode.current.textSecondary())
                    )
                }

                Row(Modifier.gap(1.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center)) {
                    listOf("TCS", "Infosys", "Wipro", "Accenture", "HCL", "Cognizant", "Google", "Microsoft", "Amazon", "IBM").forEach { company ->
                        CompanyBadge(company)
                    }
                }
            }
        }

        // Recent Placement Drives - full-width horizontal cards
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem, leftRight = 2.cssRem).backgroundColor(ColorMode.current.surface()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(Modifier.gap(1.cssRem).textCenter()) {
                    SpanText(
                        "Recent Placement Drives",
                        Modifier
                            .fontSize(3.cssRem)
                            .fontWeight(800)
                            .color(ColorMode.current.textPrimary())
                    )
                    SpanText(
                        "Success stories from our latest recruitment campaigns",
                        Modifier
                            .fontSize(1.25.cssRem)
                            .color(ColorMode.current.textSecondary())
                    )
                }

                // Horizontal grid of cards
                Row(Modifier.gap(2.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center).fillMaxWidth()) {
                    PlacementDriveCard("TCS Ninja Hiring Drive", "350+ students placed", ColorTheme.primaryBlue, "💼")
                    PlacementDriveCard("Infosys HackWithInfy", "120+ offers", ColorTheme.accentPurple, "🚀")
                    PlacementDriveCard("Wipro Elite NTH", "180+ selections", ColorTheme.accentOrange, "⭐")
                    PlacementDriveCard("Accenture Campus Connect", "200+ placements", ColorTheme.accentGreen, "✨")
                }
            }
        }

        // Placement Cell Services - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem).backgroundColor(ColorMode.current.background()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(Modifier.gap(1.cssRem).textCenter()) {
                    SpanText(
                        "Placement Cell Services",
                        Modifier
                            .fontSize(3.cssRem)
                            .fontWeight(800)
                            .color(ColorMode.current.textPrimary())
                    )
                    SpanText(
                        "We prepare you for success",
                        Modifier
                            .fontSize(1.25.cssRem)
                            .color(ColorMode.current.textSecondary())
                    )
                }

                Row(Modifier.gap(2.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center)) {
                    ServiceCard("📝", "Resume Building", "Professional CV/resume workshops")
                    ServiceCard("🎤", "Mock Interviews", "Practice with industry experts")
                    ServiceCard("💡", "Aptitude Training", "Quantitative & reasoning sessions")
                    ServiceCard("🌟", "Soft Skills", "Communication & personality development")
                    ServiceCard("🔗", "Industry Connects", "Networking with recruiters")
                    ServiceCard("📊", "Career Guidance", "One-on-one counseling sessions")
                }
            }
        }

        // CTA Section - full-width
        Div(
            Modifier
                .fillMaxWidth()
                .padding(topBottom = 5.cssRem)
                .backgroundColor(rgba(59, 130, 246, 0.1))
                .toAttrs()
        ) {
            Column(
                Modifier.fillMaxWidth().gap(2.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SpanText(
                    "Ready to Launch Your Career?",
                    Modifier
                        .fontSize(3.cssRem)
                        .fontWeight(800)
                        .color(ColorMode.current.textPrimary())
                )
                SpanText(
                    "Join our placement program and connect with top companies for your dream job.",
                    Modifier
                        .fontSize(1.25.cssRem)
                        .color(ColorMode.current.textSecondary())
                        .lineHeight(1.6)
                )
                CTAButton("Register for Placement", { ctx.router.navigateTo("/admissions") }, size = ButtonSize.LARGE)
            }
        }
    }
}

@Composable
private fun PlacementStat(value: String, label: String, icon: String) {
    Column(
        Modifier.gap(0.5.cssRem).textCenter().minWidth(200.px),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(icon, Modifier.fontSize(2.5.cssRem))
        SpanText(
            value,
            Modifier
                .fontSize(3.cssRem)
                .fontWeight(900)
                .color(rgba(255, 255, 255, 1.0))
        )
        SpanText(
            label,
            Modifier
                .fontSize(1.125.cssRem)
                .color(rgba(255, 255, 255, 0.9))
        )
    }
}

@Composable
private fun CompanyBadge(name: String) {
    Div(
        Modifier
            .padding(0.875.cssRem, 1.5.cssRem)
            .borderRadius(12.px)
            .backgroundColor(ColorMode.current.surface())
            .border(1.px, LineStyle.Solid, ColorMode.current.border())
            .boxShadow(0.px, 2.px, 8.px, 0.px, rgba(0, 0, 0, 0.06))
            .fontSize(1.cssRem)
            .fontWeight(600)
            .color(ColorMode.current.textPrimary())
            .toAttrs()
    ) {
        SpanText(name)
    }
}

@Composable
private fun PlacementDriveCard(title: String, subtitle: String, accentColor: CSSColorValue, icon: String) {
    ModernCard(
        Modifier
            .minWidth(280.px)
            .maxWidth(320.px)
            .flex(1)
    ) {
        Column(
            Modifier.gap(1.5.cssRem).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon circle
            Box(
                Modifier
                    .size(80.px)
                    .borderRadius(50.percent)
                    .backgroundColor(accentColor)
                    .opacity(0.80)
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
            ) {
                SpanText(
                    icon,
                    Modifier.fontSize(2.5.cssRem)
                )
            }

            Column(Modifier.gap(0.5.cssRem).textCenter(), horizontalAlignment = Alignment.CenterHorizontally) {
                SpanText(
                    title,
                    Modifier
                        .fontSize(1.25.cssRem)
                        .fontWeight(700)
                        .color(ColorMode.current.textPrimary())
                        .lineHeight(1.3)
                )
                SpanText(
                    subtitle,
                    Modifier
                        .fontSize(1.cssRem)
                        .fontWeight(600)
                        .color(accentColor)
                )
            }
        }
    }
}

@Composable
private fun ServiceCard(icon: String, title: String, description: String) {
    ModernCard(
        Modifier.minWidth(280.px).maxWidth(320.px)
    ) {
        Column(Modifier.gap(1.cssRem).textCenter(), horizontalAlignment = Alignment.CenterHorizontally) {
            SpanText(icon, Modifier.fontSize(3.cssRem))
            SpanText(
                title,
                Modifier
                    .fontSize(1.25.cssRem)
                    .fontWeight(700)
                    .color(ColorMode.current.textPrimary())
            )
            SpanText(
                description,
                Modifier
                    .fontSize(0.95.cssRem)
                    .color(ColorMode.current.textSecondary())
            )
        }
    }
}
