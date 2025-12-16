package edu.collage.deeksham.pages.admin

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@Page("/admin")
@Composable
fun AdminDashboard() {
    var isAuthenticated by remember { mutableStateOf(false) }

    if (!isAuthenticated) {
        AdminLogin { isAuthenticated = true }
    } else {
        AdminDashboardContent()
    }
}

@Composable
fun AdminLogin(onLogin: () -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var colorMode by ColorMode.currentState

    Box(
        Modifier
            .fillMaxSize()
            .themeBackground(colorMode)
            .padding(20.px),
        contentAlignment = Alignment.Center
    ) {
        Column(
            Modifier
                .maxWidth(400.px)
                .padding(40.px)
                .borderRadius(12.px)
                .themeSurface(colorMode)
                .themeShadowHover(colorMode)
        ) {
            // Header with Theme Toggle
            Row(
                Modifier
                    .fillMaxWidth()
                    .margin(bottom = 10.px),
            ) {
                H2(
                    attrs = Modifier
                        .flexGrow(1.0)
                        .textAlign(TextAlign.Left)
                        .fontSize(28.px)
                        .fontWeight(FontWeight.Bold)
                        .themeText(colorMode)
                        .toAttrs()
                ) {
                    Text("Admin Login")
                }
                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.SECONDARY)
                        .fontSize(14.px)
                        .padding(8.px, 12.px)
                        .toAttrs {
                            onClick {
                                colorMode = if (colorMode == ColorMode.LIGHT) ColorMode.DARK else ColorMode.LIGHT
                            }
                            attr("title", "Toggle light/dark theme")
                        }
                ) {
                    Text(if (colorMode == ColorMode.LIGHT) "🌙 Dark" else "☀️ Light")
                }
            }

            P(
                attrs = Modifier
                    .fillMaxWidth()
                    .textAlign(TextAlign.Center)
                    .margin(bottom = 30.px)
                    .fontSize(14.px)
                    .themeTextSecondary(colorMode)
                    .toAttrs()
            ) {
                Text("Enter your credentials to access the admin panel")
            }

            // Username Field
            Div(
                attrs = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 20.px)
                    .toAttrs()
            ) {
                Label(
                    attrs = Modifier
                        .themeFormLabel(colorMode)
                        .toAttrs()
                ) {
                    Text("Username")
                }
                Input(
                    type = InputType.Text,
                    attrs = Modifier
                        .fillMaxWidth()
                        .themeInput(colorMode)
                        .toAttrs {
                            value(username)
                            onInput { username = it.value }
                            attr("placeholder", "Enter username")
                        }
                )
            }

            // Password Field
            Div(
                attrs = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 25.px)
                    .toAttrs()
            ) {
                Label(
                    attrs = Modifier
                        .themeFormLabel(colorMode)
                        .toAttrs()
                ) {
                    Text("Password")
                }
                Input(
                    type = InputType.Password,
                    attrs = Modifier
                        .fillMaxWidth()
                        .themeInput(colorMode)
                        .toAttrs {
                            value(password)
                            onInput { password = it.value }
                            attr("placeholder", "Enter password")
                        }
                )
            }

            // Error Message
            if (error.isNotEmpty()) {
                val colors = AdminTheme.getColors(colorMode)
                P(
                    attrs = Modifier
                        .fillMaxWidth()
                        .padding(12.px)
                        .margin(bottom = 15.px)
                        .borderRadius(6.px)
                        .background(AdminTheme.getColors(colorMode).dangerTint)
                        .color(colors.danger)
                        .fontSize(14.px)
                        .textAlign(TextAlign.Center)
                        .fontWeight(FontWeight.Medium)
                        .toAttrs()
                ) {
                    Text(error)
                }
            }

            // Login Button
            Button(
                attrs = Modifier
                    .fillMaxWidth()
                    .themeButton(colorMode, ButtonVariant.PRIMARY)
                    .fontSize(16.px)
                    .padding(12.px, 16.px)
                    .fontWeight(FontWeight.Bold)
                    .toAttrs {
                        onClick {
                            if (username.isNotEmpty() && password.isNotEmpty()) {
                                if (username == "admin" && password == "admin123") {
                                    onLogin()
                                } else {
                                    error = "Invalid username or password"
                                }
                            } else {
                                error = "Please fill in all fields"
                            }
                        }
                    }
            ) {
                Text("Login")
            }
        }
    }
}

@Composable
fun AdminDashboardContent() {
    var selectedTab by remember { mutableStateOf("dashboard") }
    var colorMode by ColorMode.currentState

    Box(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxSize()) {
            // Sidebar
            AdminSidebar(selectedTab) { selectedTab = it }

            // Main Content
            Column(
                Modifier
                    .fillMaxSize()
                    .themeBackground(colorMode)
                    .padding(30.px)
                    .overflow(Overflow.Auto)
            ) {
                when (selectedTab) {
                    "dashboard" -> DashboardView()
                    "faculty" -> FacultyManagement()
                    "events" -> EventsManagement()
                    "gallery" -> GalleryManagement()
                    "admissions" -> AdmissionsManagement()
                    "courses" -> CoursesManagement()
                    "placements" -> PlacementsManagement()
                    "news" -> NewsManagement()
                    else -> DashboardView()
                }
            }
        }
    }
}

@Composable
fun AdminSidebar(selectedTab: String, onTabChange: (String) -> Unit) {
    var colorMode by ColorMode.currentState
    val colors = AdminTheme.getColors(colorMode)

    Column(
        Modifier
            .width(280.px)
            .fillMaxHeight()
            .themeSidebar(colorMode)
    ) {
        // Logo/Title + Theme Toggle
        Row(Modifier.fillMaxWidth().margin(bottom = 24.px),) {
            H3(
                attrs = Modifier
                    .flexGrow(1.0)
                    .fontSize(24.px)
                    .fontWeight(FontWeight.Bold)
                    .color(colors.primary)
                    .toAttrs()
            ) {
                Text("Admin Panel")
            }
            Button(
                attrs = Modifier
                    .themeButton(colorMode, ButtonVariant.SECONDARY)
                    .fontSize(12.px)
                    .padding(6.px, 10.px)
                    .toAttrs {
                        onClick {
                            colorMode = if (colorMode == ColorMode.LIGHT) ColorMode.DARK else ColorMode.LIGHT
                        }
                        attr("title", "Toggle light/dark theme")
                    }
            ) {
                Text(if (colorMode == ColorMode.LIGHT) "🌙" else "☀️")
            }
        }

        // Menu Items
        AdminMenuItem("dashboard", "📊 Dashboard", selectedTab, onTabChange)
        AdminMenuItem("faculty", "👥 Faculty", selectedTab, onTabChange)
        AdminMenuItem("events", "📅 Events", selectedTab, onTabChange)
        AdminMenuItem("gallery", "🖼️ Gallery", selectedTab, onTabChange)
        AdminMenuItem("admissions", "✉️ Admissions", selectedTab, onTabChange)
        AdminMenuItem("courses", "📚 Courses", selectedTab, onTabChange)
        AdminMenuItem("placements", "💼 Placements", selectedTab, onTabChange)
        AdminMenuItem("news", "📰 News", selectedTab, onTabChange)
    }
}

@Composable
fun AdminMenuItem(
    id: String,
    label: String,
    selectedTab: String,
    onTabChange: (String) -> Unit
) {
    val isSelected = selectedTab == id
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .fillMaxWidth()
            .themeSidebarItem(colorMode, isSelected)
            .toAttrs {
                onClick { onTabChange(id) }
            }
    ) {
        Text(label)
    }
}

@Composable
fun DashboardView() {
    val colorMode = ColorMode.current
    val colors = AdminTheme.getColors(colorMode)

    Column(Modifier.fillMaxWidth()) {
        H2(
            attrs = Modifier
                .margin(bottom = 30.px)
                .fontSize(32.px)
                .fontWeight(FontWeight.Bold)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text("Dashboard")
        }

        // Stats Cards
        Row(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
                .flexWrap(FlexWrap.Wrap)
        ) {
            StatCard("Total Faculty", "45", colors.primary)
            StatCard("Active Events", "12", colors.success)
            StatCard("Gallery Items", "150", colors.warning)
            StatCard("Admissions", "320", colors.secondary)
        }

        // Recent Activity Section
        H3(
            attrs = Modifier
                .margin(top = 40.px, bottom = 20.px)
                .fontSize(24.px)
                .fontWeight(FontWeight.Bold)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text("Recent Activity")
        }

        Div(
            attrs = Modifier
                .fillMaxWidth()
                .padding(20.px)
                .borderRadius(12.px)
                .themeSurface(colorMode)
                .themeShadow(colorMode)
                .toAttrs()
        ) {
            P(
                attrs = Modifier
                    .color(Colors.Gray)
                    .fontSize(14.px)
                    .toAttrs()
            ) {
                Text("No recent activity to display")
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, color: CSSColorValue) {
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .width(240.px)
            .themeStatCard(colorMode)
            .toAttrs()
    ) {
        P(
            attrs = Modifier
                .margin(bottom = 12.px)
                .fontSize(14.px)
                .themeTextSecondary(colorMode)
                .toAttrs()
        ) {
            Text(title)
        }
        H3(
            attrs = Modifier
                .fontSize(36.px)
                .fontWeight(FontWeight.Bold)
                .color(color)
                .toAttrs()
        ) {
            Text(value)
        }
    }
}
