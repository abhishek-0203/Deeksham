package edu.collage.deeksham.pages.courses

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.layout.Layout
import edu.collage.deeksham.components.layouts.PageLayoutData
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

val CategoryGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(2.cssRem)
            .fillMaxWidth()
            .maxWidth(1200.px)
    }

    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(3) { size(1.fr) } }
    }

    Breakpoint.SM {
        Modifier.gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
}

@InitRoute
fun initCourses(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Courses"))
}

@Page(routeOverride = "/courses")
@Layout(".components.layouts.PageLayout")
@Composable
fun CoursesListPage() {

    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section
        Div(
            Modifier
                .minHeight(90.vh)
                .fillMaxWidth()
                .display(DisplayStyle.Flex)
                .flexDirection(FlexDirection.Column)
                .justifyContent(JustifyContent.Center)
                .alignItems(AlignItems.Center)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(66, 135, 245),
                        to = rgb(139, 92, 246)
                    )
                )
                .position(Position.Relative)
                .padding(leftRight = 2.cssRem, topBottom = 4.cssRem)
                .toAttrs()
        ) {
            // Decorative circles
            Div(Modifier
                .position(Position.Absolute)
                .top(10.percent)
                .left(5.percent)
                .size(300.px)
                .borderRadius(50.percent)
                .backgroundColor(rgba(255, 255, 255, 0.1))
                .toAttrs()
            ) {}

            Div(Modifier
                .position(Position.Absolute)
                .bottom(15.percent)
                .right(8.percent)
                .size(200.px)
                .borderRadius(50.percent)
                .backgroundColor(rgba(255, 255, 255, 0.08))
                .toAttrs()
            ) {}

            // Content
            Column(
                Modifier
                    .gap(2.cssRem)
                    .zIndex(1)
                    .textAlign(TextAlign.Center)
                    .maxWidth(1000.px)
            ) {
                // Subtitle badge
                Div(Modifier
                    .display(DisplayStyle.InlineBlock)
                    .padding(0.5.cssRem, 1.5.cssRem)
                    .borderRadius(50.px)
                    .backgroundColor(rgba(255, 255, 255, 0.2))
                    .color(Color.white)
                    .fontSize(0.9.cssRem)
                    .fontWeight(600)
                    .letterSpacing(0.1.cssRem)
                    .toAttrs()
                ) {
                    Text("✨ ACADEMIC EXCELLENCE")
                }

                H1(attrs = Modifier
                    .fontSize(4.cssRem)
                    .fontWeight(900)
                    .color(Color.white)
                    .margin(0.px)
                    .lineHeight(1.2)
                    .letterSpacing((-0.02).cssRem)
                    .toAttrs()
                ) {
                    Text("Discover Programs")
                    Br()
                    Text("That Inspire Excellence")
                }

                P(attrs = Modifier
                    .fontSize(1.3.cssRem)
                    .color(rgba(255, 255, 255, 0.95))
                    .maxWidth(800.px)
                    .lineHeight(1.6)
                    .toAttrs {
                        style {
                            property("margin-left", "auto")
                            property("margin-right", "auto")
                        }
                    }
                ) {
                    Text("Explore our curated undergraduate and postgraduate courses designed to elevate your skills, expand your knowledge, and accelerate your career in today's dynamic world.")
                }

                // Enhanced CTA Buttons
                Row(Modifier
                    .gap(1.5.cssRem)
                    .margin(top = 1.5.cssRem)
                    .justifyContent(JustifyContent.Center)
                    .flexWrap(FlexWrap.Wrap)
                ) {
                    A(href = "#courses", attrs = Modifier
                        .padding(1.cssRem, 2.cssRem)
                        .borderRadius(12.px)
                        .backgroundColor(Color.white)
                        .color(rgb(66, 135, 245))
                        .fontSize(1.1.cssRem)
                        .fontWeight(600)
                        .boxShadow(0.px, 10.px, 30.px, 0.px, rgba(0, 0, 0, 0.2))
                        .toAttrs()
                    ) {
                        Text("📚 Browse All Courses")
                    }

                    A(href = "/admissions", attrs = Modifier
                        .padding(1.cssRem, 2.cssRem)
                        .borderRadius(12.px)
                        .backgroundColor(rgba(255, 255, 255, 0.15))
                        .color(Color.white)
                        .fontSize(1.1.cssRem)
                        .fontWeight(600)
                        .border(2.px, LineStyle.Solid, rgba(255, 255, 255, 0.3))
                        .toAttrs()
                    ) {
                        Text("🎓 Apply Now")
                    }
                }
            }
        }

        // Stats Section
        Div(Modifier
            .fillMaxWidth()
            .backgroundColor(Color.white)
            .padding(topBottom = 4.cssRem, leftRight = 2.cssRem)
            .toAttrs()
        ) {
            Div(Modifier
                .maxWidth(1200.px)
                .display(DisplayStyle.Flex)
                .justifyContent(JustifyContent.SpaceAround)
                .gap(2.cssRem)
                .flexWrap(FlexWrap.Wrap)
                .toAttrs {
                    style {
                        property("margin-left", "auto")
                        property("margin-right", "auto")
                    }
                }
            ) {
                // Stat 1
                Column(Modifier.textAlign(TextAlign.Center).minWidth(150.px)) {
                    H2(attrs = Modifier
                        .fontSize(3.5.cssRem)
                        .fontWeight(900)
                        .color(rgb(66, 135, 245))
                        .margin(0.px)
                        .toAttrs()
                    ) { Text("50+") }
                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .color(rgb(100, 100, 100))
                        .margin(top = 0.5.cssRem)
                        .fontWeight(600)
                        .toAttrs()
                    ) { Text("Programs Offered") }
                }

                // Stat 2
                Column(Modifier.textAlign(TextAlign.Center).minWidth(150.px)) {
                    H2(attrs = Modifier
                        .fontSize(3.5.cssRem)
                        .fontWeight(900)
                        .color(rgb(139, 92, 246))
                        .margin(0.px)
                        .toAttrs()
                    ) { Text("5000+") }
                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .color(rgb(100, 100, 100))
                        .margin(top = 0.5.cssRem)
                        .fontWeight(600)
                        .toAttrs()
                    ) { Text("Students Enrolled") }
                }

                // Stat 3
                Column(Modifier.textAlign(TextAlign.Center).minWidth(150.px)) {
                    H2(attrs = Modifier
                        .fontSize(3.5.cssRem)
                        .fontWeight(900)
                        .color(rgb(16, 185, 129))
                        .margin(0.px)
                        .toAttrs()
                    ) { Text("95%") }
                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .color(rgb(100, 100, 100))
                        .margin(top = 0.5.cssRem)
                        .fontWeight(600)
                        .toAttrs()
                    ) { Text("Placement Rate") }
                }

                // Stat 4
                Column(Modifier.textAlign(TextAlign.Center).minWidth(150.px)) {
                    H2(attrs = Modifier
                        .fontSize(3.5.cssRem)
                        .fontWeight(900)
                        .color(rgb(245, 158, 11))
                        .margin(0.px)
                        .toAttrs()
                    ) { Text("200+") }
                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .color(rgb(100, 100, 100))
                        .margin(top = 0.5.cssRem)
                        .fontWeight(600)
                        .toAttrs()
                    ) { Text("Expert Faculty") }
                }
            }
        }

        // Course Categories Section
        Div(Modifier
            .fillMaxWidth()
            .backgroundColor(rgb(249, 250, 251))
            .padding(topBottom = 5.cssRem, leftRight = 2.cssRem)
            .toAttrs()
        ) {
            Div(Modifier
                .maxWidth(1200.px)
                .toAttrs {
                    style {
                        property("margin-left", "auto")
                        property("margin-right", "auto")
                    }
                }
            ) {
                Column(Modifier.gap(3.cssRem)) {
                Column(Modifier.textAlign(TextAlign.Center).gap(1.cssRem)) {
                    H2(attrs = Modifier
                        .fontSize(2.8.cssRem)
                        .fontWeight(800)
                        .color(rgb(17, 24, 39))
                        .margin(0.px)
                        .toAttrs()
                    ) {
                        Text("Popular Course Categories")
                    }
                    P(attrs = Modifier
                        .fontSize(1.2.cssRem)
                        .color(rgb(107, 114, 128))
                        .maxWidth(700.px)
                        .toAttrs {
                            style {
                                property("margin-left", "auto")
                                property("margin-right", "auto")
                            }
                        }
                    ) {
                        Text("Choose from diverse fields of study tailored to meet industry demands")
                    }
                }

                // Category Cards - Vertical Layout (Centered)
                Div(Modifier
                    .fillMaxWidth()
                    .display(DisplayStyle.Flex)
                    .justifyContent(JustifyContent.Center)
                    .padding(leftRight = 2.cssRem)
                    .toAttrs()
                ) {
                    Div(
                        CategoryGridStyle.toModifier()
                            .toAttrs {
                                style {
                                    property("grid-template-columns", "repeat(3, 1fr)")
                                    property("margin", "0 auto")
                                }
                            }
                    ) {
                        CategoryCard("💼", "Business & Management", "MBA, BBA, Finance")
                        CategoryCard("💻", "Computer Science", "B.Tech, M.Tech, AI/ML")
                        CategoryCard("🔬", "Sciences", "B.Sc, M.Sc, Research")
                        CategoryCard("🎨", "Arts & Humanities", "BA, MA, Literature")
                        CategoryCard("⚖️", "Law & Legal Studies", "LLB, LLM, Corporate Law")
                        CategoryCard("🏥", "Healthcare", "Nursing, Pharmacy, Allied")
                    }
                }
            }
            }
        }


    }
}

@Composable
private fun CategoryCard(icon: String, title: String, subtitle: String) {
    Div(Modifier
        .backgroundColor(Color.white)
        .borderRadius(16.px)
        .padding(topBottom = 3.cssRem, leftRight = 2.cssRem)
        .minHeight(220.px)
        .boxShadow(0.px, 4.px, 20.px, 0.px, rgba(0, 0, 0, 0.08))
        .cursor(Cursor.Pointer)
        .toAttrs {
            style {
                property("border", "2px solid rgba(0, 0, 0, 0.05)")
                property("transition", "all 0.3s ease")
                property("display", "flex")
                property("flex-direction", "column")
                property("justify-content", "center")
            }
        }
    ) {
        Column(Modifier.gap(1.5.cssRem).textAlign(TextAlign.Center)) {
            // Icon
            Div(Modifier
                .fontSize(4.cssRem)
                .toAttrs()
            ) {
                Text(icon)
            }

            // Title
            H3(attrs = Modifier
                .fontSize(1.4.cssRem)
                .fontWeight(700)
                .color(rgb(17, 24, 39))
                .margin(0.px)
                .lineHeight(1.3)
                .toAttrs()
            ) {
                Text(title)
            }

            // Subtitle
            P(attrs = Modifier
                .fontSize(1.cssRem)
                .color(rgb(107, 114, 128))
                .margin(0.px)
                .lineHeight(1.5)
                .toAttrs()
            ) {
                Text(subtitle)
            }
        }
    }
}

