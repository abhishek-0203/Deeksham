package edu.collage.deeksham.pages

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
import edu.collage.deeksham.models.Faculty
import edu.collage.deeksham.toSitePalette
import edu.collage.deeksham.utils.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

val FacultySectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 5.cssRem)
    }
}

val FacultyGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(2.cssRem)
            .padding(leftRight = 2.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier
            .padding(leftRight = 3.cssRem)
            .gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.LG {
        Modifier
            .padding(leftRight = 4.cssRem)
            .gridTemplateColumns { repeat(3) { size(1.fr) } }
    }
}

@InitRoute
fun initFacultyPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Faculty"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun FacultyPage() {
    val facultyState = remember { mutableStateOf<List<Faculty>>(emptyList()) }
    var selectedDepartment by remember { mutableStateOf("All") }

    // Sample faculty data
    LaunchedEffect(Unit) {
        facultyState.value = listOf(
            Faculty(
                id = "1",
                name = "Dr. Rajesh Kumar",
                designation = "Professor & Head",
                department = "Computer Science",
                qualifications = listOf("Ph.D. in Computer Science", "M.Tech in CSE"),
                specialization = "Artificial Intelligence, Machine Learning",
                experience = "15 years",
                email = "rajesh.kumar@deeksham.edu",
                phone = "+91 98765 43210",
                image = "https://placehold.co/300x300/4287f5/ffffff?text=RK"
            ),
            Faculty(
                id = "2",
                name = "Dr. Priya Sharma",
                designation = "Associate Professor",
                department = "Electronics",
                qualifications = listOf("Ph.D. in Electronics Engineering", "M.Tech in VLSI"),
                specialization = "VLSI Design, Embedded Systems",
                experience = "12 years",
                email = "priya.sharma@deeksham.edu",
                phone = "+91 98765 43211",
                image = "https://placehold.co/300x300/8b5cf6/ffffff?text=PS"
            ),
            Faculty(
                id = "3",
                name = "Prof. Amit Verma",
                designation = "Assistant Professor",
                department = "Mechanical",
                qualifications = listOf("M.Tech in Mechanical Engineering"),
                specialization = "Thermodynamics, CAD/CAM",
                experience = "8 years",
                email = "amit.verma@deeksham.edu",
                phone = "+91 98765 43212",
                image = "https://placehold.co/300x300/22c55e/ffffff?text=AV"
            ),
            Faculty(
                id = "4",
                name = "Dr. Sneha Reddy",
                designation = "Professor",
                department = "Management",
                qualifications = listOf("Ph.D. in Business Administration", "MBA"),
                specialization = "Marketing, Strategic Management",
                experience = "18 years",
                email = "sneha.reddy@deeksham.edu",
                phone = "+91 98765 43213",
                image = "https://placehold.co/300x300/f59e0b/ffffff?text=SR"
            ),
            Faculty(
                id = "5",
                name = "Dr. Arjun Patel",
                designation = "Associate Professor",
                department = "Computer Science",
                qualifications = listOf("Ph.D. in Data Science", "M.Tech in CSE"),
                specialization = "Big Data, Cloud Computing",
                experience = "10 years",
                email = "arjun.patel@deeksham.edu",
                phone = "+91 98765 43214",
                image = "https://placehold.co/300x300/ec4899/ffffff?text=AP"
            ),
            Faculty(
                id = "6",
                name = "Prof. Kavita Singh",
                designation = "Assistant Professor",
                department = "Commerce",
                qualifications = listOf("M.Com", "NET"),
                specialization = "Accounting, Taxation",
                experience = "6 years",
                email = "kavita.singh@deeksham.edu",
                phone = "+91 98765 43215",
                image = "https://placehold.co/300x300/06b6d4/ffffff?text=KS"
            )
        )
    }

    val departments = listOf("All", "Computer Science", "Electronics", "Mechanical", "Management", "Commerce")
    val filteredFaculty = if (selectedDepartment == "All") {
        facultyState.value
    } else {
        facultyState.value.filter { it.department == selectedDepartment }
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
                        from = rgb(139, 92, 246),
                        to = rgb(168, 85, 247)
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
                        "👨‍🏫",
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
                    Text("Our Faculty")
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
                    Text("Meet our experienced and dedicated faculty members committed to excellence in education and research")
                }
            }
        }

        // Main Content - full-width edge-to-edge
        Div(FacultySectionStyle.toModifier().toAttrs()) {
            Column(
                modifier = Modifier.fillMaxWidth().gap(3.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Department Filter Section
                Div(
                    Modifier
                        .fillMaxWidth()
                        .padding(leftRight = 2.cssRem)
                        .toAttrs()
                ) {
                    Column(
                        Modifier.fillMaxWidth().gap(2.cssRem),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        H2(attrs = Modifier.fontSize(2.2.cssRem).textCenter().margin(bottom = 1.5.cssRem).fontWeight(800).toAttrs()) {
                            Text("Filter by Department")
                        }

                        Row(
                            modifier = Modifier
                                .gap(1.cssRem)
                                .flexWrap(FlexWrap.Wrap)
                                .justifyContent(JustifyContent.Center)
                                .margin(bottom = 1.cssRem),
                        ) {
                            departments.forEach { dept ->
                                Div(
                                    Modifier
                                        .padding(0.8.cssRem, 1.5.cssRem)
                                        .borderRadius(25.px)
                                        .backgroundColor(
                                            if (dept == selectedDepartment)
                                                ColorMode.current.toSitePalette().brand.primary
                                            else
                                                ColorMode.current.toSitePalette().nearBackground
                                        )
                                        .color(
                                            if (dept == selectedDepartment)
                                                rgba(255, 255, 255, 1.0)
                                            else
                                                when (ColorMode.current) {
                                                    ColorMode.LIGHT -> rgba(0, 0, 0, 1.0)
                                                    ColorMode.DARK -> rgba(255, 255, 255, 1.0)
                                                }
                                        )
                                        .cursorPointer()
                                        .onClick { selectedDepartment = dept }
                                        .fontWeightMedium()
                                        .toAttrs()
                                ) {
                                    Text(dept)
                                }
                            }
                        }
                    }
                }

                // Faculty Grid - full-width
                if (filteredFaculty.isEmpty()) {
                    Div(
                        Modifier
                            .fillMaxWidth()
                            .textCenter()
                            .padding(3.cssRem)
                            .toAttrs()
                    ) {
                        SpanText("No faculty members found in this department", Modifier.fontSize(1.2.cssRem).opacity(0.7))
                    }
                } else {
                    Div(FacultyGridStyle.toModifier().toAttrs()) {
                        filteredFaculty.forEach { faculty ->
                            FacultyCard(faculty)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FacultyCard(faculty: Faculty) {
    Div(
        Modifier
            .padding(2.cssRem)
            .borderRadius(16.px)
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .boxShadow(
                offsetX = 0.px,
                offsetY = 8.px,
                blurRadius = 24.px,
                spreadRadius = 0.px,
                color = rgba(0, 0, 0, 0.12)
            )
            .toAttrs()
    ) {
        Column(Modifier.gap(1.5.cssRem).textCenter(), horizontalAlignment = Alignment.CenterHorizontally) {
            // Avatar with gradient background
            Div(
                Modifier
                    .width(100.px)
                    .height(100.px)
                    .borderRadius(50.percent)
                    .backgroundColor(ColorMode.current.toSitePalette().brand.primary)
                    .opacity(0.15)
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .fontSize(2.8.cssRem)
                    .toAttrs()
            ) {
                Text("👤")
            }

            // Name
            H3(attrs = Modifier.fontSize(1.5.cssRem).margin(0.px).fontWeight(700).toAttrs()) {
                Text(faculty.name)
            }

            // Designation with accent color
            P(attrs = Modifier.fontSize(1.1.cssRem).fontWeightMedium().color(ColorMode.current.toSitePalette().brand.primary).margin(0.px).toAttrs()) {
                Text(faculty.designation)
            }

            // Department badge with better styling
            Div(
                Modifier
                    .padding(0.5.cssRem, 1.cssRem)
                    .borderRadius(20.px)
                    .backgroundColor(rgba(66, 135, 245, 0.12))
                    .fontSize(0.95.cssRem)
                    .fontWeightMedium()
                    .color(ColorMode.current.toSitePalette().brand.primary)
                    .toAttrs()
            ) {
                Text(faculty.department)
            }

            // Qualifications with improved spacing
            Column(Modifier.gap(0.3.cssRem)) {
                faculty.qualifications.forEach { qual ->
                    P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.8).margin(0.px).toAttrs()) {
                        Text("✓ $qual")
                    }
                }
            }

            // Specialization with better presentation
            Div(
                Modifier
                    .padding(1.cssRem)
                    .borderRadius(8.px)
                    .backgroundColor(rgba(66, 135, 245, 0.08))
                    .toAttrs()
            ) {
                P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.85).margin(0.px).fontWeightMedium().toAttrs()) {
                    Text("🎯 ${faculty.specialization}")
                }
            }

            // Experience badge
            Div(
                Modifier
                    .padding(0.5.cssRem, 1.cssRem)
                    .borderRadius(20.px)
                    .backgroundColor(rgba(34, 197, 94, 0.1))
                    .fontSize(0.9.cssRem)
                    .color(rgba(34, 197, 94, 1.0))
                    .toAttrs()
            ) {
                Text("📚 ${faculty.experience} experience")
            }

            // Contact section with improved styling
            Column(Modifier.gap(0.5.cssRem).margin(top = 1.cssRem).fillMaxWidth()) {
                Div(
                    Modifier
                        .fillMaxWidth()
                        .padding(0.8.cssRem)
                        .borderRadius(8.px)
                        .backgroundColor(rgba(0, 0, 0, 0.03))
                        .toAttrs()
                ) {
                    P(attrs = Modifier.fontSize(0.9.cssRem).opacity(0.8).margin(0.px).toAttrs()) {
                        Text("📧 ${faculty.email}")
                    }
                }
                if (!faculty.phone.isNullOrEmpty()) {
                    Div(
                        Modifier
                            .fillMaxWidth()
                            .padding(0.8.cssRem)
                            .borderRadius(8.px)
                            .backgroundColor(rgba(0, 0, 0, 0.03))
                            .toAttrs()
                    ) {
                        P(attrs = Modifier.fontSize(0.9.cssRem).opacity(0.8).margin(0.px).toAttrs()) {
                            Text("📞 ${faculty.phone}")
                        }
                    }
                }
            }
        }
    }
}
