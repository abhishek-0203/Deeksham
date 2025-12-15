package edu.collage.deeksham.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.functions.linearGradient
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
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.components.ui.*
import edu.collage.deeksham.theme.*

// Modern Hero Style with gradient
val ModernHeroStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .minHeight(600.px)
            .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
            .backgroundColor(rgba(59, 130, 246, 0.05))
    }
    Breakpoint.MD {
        Modifier.minHeight(700.px).padding(topBottom = 7.cssRem)
    }
}

// Modern grid with responsive breakpoints
val ModernGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(2.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(3) { size(1.fr) } }
    }
}

@InitRoute
fun initHomePage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Home - Deeksham College"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun HomePage() {
    val ctx = rememberPageContext()

    Column(Modifier.fillMaxWidth()) {
        // Hero Section - full-width with background image and overlay
        Div(
            Modifier
                .fillMaxWidth()
                .minHeight(650.px)
                .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
                .backgroundColor(ColorTheme.primaryBlue)
                .position(Position.Relative)
                .backgroundImage(
                    linearGradient(
                        rgba(37, 99, 235, 0.9),
                        rgba(96, 165, 250, 0.7),
                        135.deg
                    )
                )
                .toAttrs()
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(2.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Announcement Badge
                Div(
                    Modifier
                        .padding(0.5.cssRem, 1.cssRem)
                        .backgroundColor(rgba(255, 255, 255, 0.15))
                        .borderRadius(50.px)
                        .border(
                            width = 1.px,
                            style = LineStyle.Solid,
                            color = rgba(255, 255, 255, 0.3)
                        )
                        .toAttrs()
                ) {
                    SpanText(
                        "📌 Admissions Open for 2025-26",
                        Modifier
                            .fontSize(0.9.cssRem)
                            .fontWeight(600)
                            .color(rgba(255, 255, 255, 0.95))
                    )
                }

                // Main Title
                SpanText(
                    "Shape Your Future at Deeksham",
                    Modifier
                        .fontSize(4.cssRem)
                        .fontWeight(900)
                        .color(rgba(255, 255, 255, 1.0))
                        .lineHeight(1.2)
                )

                // Subtitle
                SpanText(
                    "Where tradition meets innovation. Join a community of 10,000+ students pursuing excellence in academics, research, and personal growth.",
                    Modifier
                        .fontSize(1.25.cssRem)
                        .color(rgba(255, 255, 255, 0.95))
                        .lineHeight(1.6)
                        .width(700.px)
                )

                // CTA Buttons
                Row(
                    Modifier
                        .gap(1.5.cssRem)
                        .flexWrap(FlexWrap.Wrap)
                        .justifyContent(JustifyContent.Center)
                        .margin(top = 2.cssRem)
                ) {
                    CTAButton("Start Your Journey", { ctx.router.navigateTo("/admissions") }, size = ButtonSize.LARGE)
                    CTAButton("Watch Campus Tour", { }, primary = false, size = ButtonSize.LARGE)
                }

                // Stats at bottom of hero
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .gap(2.cssRem)
                        .flexWrap(FlexWrap.Wrap)
                        .justifyContent(JustifyContent.SpaceAround)
                        .margin(top = 4.cssRem),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HeroStatsItem("50+", "Years Legacy")
                    HeroStatsItem("200+", "Faculty Members")
                    HeroStatsItem("10,000+", "Active Students")
                    HeroStatsItem("95%", "Placement Rate")
                }
            }
        }

        // Features Section - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem).backgroundColor(ColorMode.current.background()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Section Header
                Column(Modifier.gap(1.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    SpanText(
                        "Why Choose Deeksham?",
                        Modifier
                            .fontSize(3.cssRem)
                            .fontWeight(800)
                            .color(ColorMode.current.textPrimary())
                    )
                    SpanText(
                        "Experience excellence in every aspect of education",
                        Modifier
                            .fontSize(1.25.cssRem)
                            .color(ColorMode.current.textSecondary())
                    )
                }

                // Features Grid
                Div(ModernGridStyle.toModifier().toAttrs()) {
                    FeatureCard("🎯", "Industry-Aligned Curriculum", "Our courses are designed in collaboration with industry leaders to ensure you're job-ready from day one.")
                    FeatureCard("🏆", "Award-Winning Faculty", "Learn from experienced professors and industry experts who are passionate about your success.")
                    FeatureCard("💻", "Modern Infrastructure", "State-of-the-art labs, libraries, and facilities equipped with the latest technology.")
                    FeatureCard("🌟", "Placement Assistance", "Dedicated placement cell with 95% success rate and connections to top companies.")
                    FeatureCard("🌍", "Global Exposure", "International partnerships, exchange programs, and global networking opportunities.")
                    FeatureCard("🎓", "Holistic Development", "Beyond academics - sports, clubs, events, and activities for complete personality development.")
                }
            }
        }

        // Programs Highlight - full-width
        Div(Modifier.fillMaxWidth().padding(topBottom = 5.cssRem).backgroundColor(ColorMode.current.surface()).toAttrs()) {
            Column(
                Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SpanText(
                    "Our Programs",
                    Modifier
                        .fontSize(3.cssRem)
                        .fontWeight(800)
                        .color(ColorMode.current.textPrimary())
                )

                Div(ModernGridStyle.toModifier().toAttrs()) {
                    ProgramCard("Computer Science & Engineering", "Bachelor of Technology", ColorTheme.primaryBlue)
                    ProgramCard("Business Administration", "MBA & BBA Programs", ColorTheme.accentPurple)
                    ProgramCard("Electronics & Communication", "Bachelor of Technology", ColorTheme.accentOrange)
                    ProgramCard("Mechanical Engineering", "Bachelor of Technology", ColorTheme.accentGreen)
                    ProgramCard("Commerce & Finance", "B.Com & M.Com", ColorTheme.accentYellow)
                    ProgramCard("Arts & Humanities", "BA & MA Programs", ColorTheme.primaryDeep)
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
                    "Ready to Start Your Journey?",
                    Modifier
                        .fontSize(3.cssRem)
                        .fontWeight(800)
                        .color(ColorMode.current.textPrimary())
                )
                SpanText(
                    "Join thousands of successful students who have transformed their careers with Deeksham College.",
                    Modifier
                        .fontSize(1.25.cssRem)
                        .color(ColorMode.current.textSecondary())
                        .lineHeight(1.6)
                )
                Row(Modifier.gap(1.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center)) {
                    CTAButton("Apply for Admission", { ctx.router.navigateTo("/admissions") }, size = ButtonSize.LARGE)
                    CTAButton("Download Brochure", { }, primary = false, size = ButtonSize.LARGE)
                }
            }
        }
    }
}

@Composable
private fun HeroStatsItem(value: String, label: String) {
    Column(
        Modifier.gap(0.25.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SpanText(
            value,
            Modifier
                .fontSize(2.cssRem)
                .fontWeight(900)
                .color(rgba(255, 255, 255, 1.0))
        )
        SpanText(
            label,
            Modifier
                .fontSize(0.95.cssRem)
                .color(rgba(255, 255, 255, 0.85))
        )
    }
}

@Composable
private fun ProgramCard(title: String, subtitle: String, accentColor: CSSColorValue) {
    ModernCard(
        Modifier
            .fillMaxWidth()
            .minHeight(180.px)
    ) {
        Column(Modifier.gap(1.cssRem)) {
            Div(
                Modifier
                    .width(50.px)
                    .height(4.px)
                    .backgroundColor(accentColor)
                    .borderRadius(2.px)
                    .toAttrs()
            ) {}

            SpanText(
                title,
                Modifier
                    .fontSize(1.5.cssRem)
                    .fontWeight(700)
                    .color(ColorMode.current.textPrimary())
            )

            SpanText(
                subtitle,
                Modifier
                    .fontSize(1.cssRem)
                    .color(ColorMode.current.textSecondary())
            )

            SpanText(
                "Learn More →",
                Modifier
                    .fontSize(0.95.cssRem)
                    .fontWeight(600)
                    .color(accentColor)
                    .cursor(Cursor.Pointer)
                    .margin(top = 0.5.cssRem)
            )
        }
    }
}
