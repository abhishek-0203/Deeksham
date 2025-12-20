package edu.collage.deeksham.components.sections

import androidx.compose.runtime.*
import com.varabyte.kobweb.browser.dom.ElementTarget
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.css.functions.clamp
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.foundation.layout.Spacer
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.icons.CloseIcon
import com.varabyte.kobweb.silk.components.icons.HamburgerIcon
import com.varabyte.kobweb.silk.components.icons.MoonIcon
import com.varabyte.kobweb.silk.components.icons.SunIcon
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.overlay.Overlay
import com.varabyte.kobweb.silk.components.overlay.OverlayVars
import com.varabyte.kobweb.silk.components.overlay.PopupPlacement
import com.varabyte.kobweb.silk.components.overlay.Tooltip
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.animation.Keyframes
import com.varabyte.kobweb.silk.style.animation.toAnimation
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.breakpoint.displayUntil
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import edu.collage.deeksham.components.widgets.IconButton
import edu.collage.deeksham.toSitePalette

// Modern color palette for NavHeader
private val NAV_PRIMARY = Color.rgb(30, 58, 138)      // Deep blue
private val NAV_PRIMARY_LIGHT = Color.rgb(59, 130, 246) // Bright blue
private val NAV_ACCENT = Color.rgb(245, 158, 11)      // Golden accent
private val NAV_TEXT_DARK = Color.rgb(15, 23, 42)     // Slate 900
private val NAV_TEXT_MUTED = Color.rgb(100, 116, 139) // Slate 500
private val NAV_BG_LIGHT = Color.rgb(255, 255, 255)
private val NAV_BG_DARK = Color.rgb(15, 23, 42)

val NavHeaderStyle = CssStyle.base {
    Modifier
        .fillMaxWidth()
        .padding(topBottom = 0.75.cssRem, leftRight = 2.cssRem)
        .position(Position.Fixed)
        .top(0.px)
        .left(0.px)
        .right(0.px)
        .zIndex(1000)
        .backgroundColor(NAV_BG_LIGHT)
        .boxShadow(
            offsetX = 0.px,
            offsetY = 4.px,
            blurRadius = 20.px,
            spreadRadius = 0.px,
            color = rgba(0, 0, 0, 0.08)
        )
        .transition(Transition.of("all", 300.ms))
}

val NavHeaderDarkStyle = CssStyle {
    Modifier.backgroundColor(NAV_BG_DARK)
}

// Style for nav link container with animated underline
val NavLinkStyle = CssStyle {
    base {
        Modifier
            .padding(topBottom = 0.5.cssRem, leftRight = 0.875.cssRem)
            .borderRadius(8.px)
            .fontSize(0.9.cssRem)
            .fontWeight(FontWeight.Medium)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("all", 200.ms))
            .position(Position.Relative)
    }
}

@Composable
private fun NavLink(path: String, text: String, isActive: Boolean = false) {
    var isHovered by remember { mutableStateOf(false) }
    val colorMode = ColorMode.current

    val textColor = when {
        isActive -> NAV_PRIMARY_LIGHT
        isHovered -> NAV_PRIMARY
        colorMode.isLight -> NAV_TEXT_DARK
        else -> Colors.White
    }

    val bgColor = when {
        isActive -> if (colorMode.isLight) rgba(59, 130, 246, 0.1) else rgba(59, 130, 246, 0.2)
        isHovered -> if (colorMode.isLight) rgba(59, 130, 246, 0.05) else rgba(59, 130, 246, 0.1)
        else -> Colors.Transparent
    }

    Link(
        path,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = NavLinkStyle.toModifier()
            .backgroundColor(bgColor)
            .color(textColor)
            .fontWeight(if (isActive) FontWeight.SemiBold else FontWeight.Medium)
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false }
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            SpanText(text)
            // Animated underline indicator
            Box(
                Modifier
                    .height(2.px)
                    .width(if (isActive || isHovered) 100.percent else 0.percent)
                    .backgroundColor(if (isActive) NAV_ACCENT else NAV_PRIMARY_LIGHT)
                    .borderRadius(1.px)
                    .margin(top = 0.25.cssRem)
                    .transition(Transition.of("width", 200.ms))
            )
        }
    }
}

@Composable
private fun MenuItems() {
    val ctx = rememberPageContext()
    val currentPath = ctx.route.path

    NavLink("/", "Home", isActive = currentPath == "/")
    NavLink("/about", "About", isActive = currentPath == "/about")
    NavLink("/courses", "Courses", isActive = currentPath.startsWith("/courses"))
    NavLink("/faculty", "Faculty", isActive = currentPath == "/faculty")
    NavLink("/admissions", "Admissions", isActive = currentPath == "/admissions")
    NavLink("/infrastructure", "Infrastructure", isActive = currentPath == "/infrastructure")
    NavLink("/gallery", "Gallery", isActive = currentPath == "/gallery")
    NavLink("/events", "Events", isActive = currentPath == "/events")
    NavLink("/placements", "Placements", isActive = currentPath == "/placements")
    NavLink("/contact", "Contact", isActive = currentPath == "/contact")
}

@Composable
private fun ColorModeButton() {
    var colorMode by ColorMode.currentState
    var isHovered by remember { mutableStateOf(false) }

    Box(
        Modifier
            .padding(0.5.cssRem)
            .borderRadius(50.percent)
            .backgroundColor(
                if (isHovered)
                    if (colorMode.isLight) rgba(59, 130, 246, 0.1) else rgba(59, 130, 246, 0.2)
                else Colors.Transparent
            )
            .transition(Transition.of("all", 200.ms))
            .cursor(Cursor.Pointer)
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false },
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = { colorMode = colorMode.opposite }
        ) {
            if (colorMode.isLight) {
                MoonIcon(Modifier.color(NAV_TEXT_DARK).fontSize(1.1.cssRem))
            } else {
                SunIcon(Modifier.color(NAV_ACCENT).fontSize(1.1.cssRem))
            }
        }
    }
    Tooltip(ElementTarget.PreviousSibling, "Toggle color mode", placement = PopupPlacement.BottomRight)
}

@Composable
private fun HamburgerButton(onClick: () -> Unit) {
    var isHovered by remember { mutableStateOf(false) }

    Box(
        Modifier
            .padding(0.5.cssRem)
            .borderRadius(8.px)
            .backgroundColor(
                if (isHovered) rgba(59, 130, 246, 0.1) else Colors.Transparent
            )
            .transition(Transition.of("all", 200.ms))
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false },
        contentAlignment = Alignment.Center
    ) {
        IconButton(onClick) {
            HamburgerIcon(Modifier.fontSize(1.25.cssRem))
        }
    }
}

@Composable
private fun CloseButton(onClick: () -> Unit) {
    var isHovered by remember { mutableStateOf(false) }

    Box(
        Modifier
            .padding(0.75.cssRem)
            .borderRadius(50.percent)
            .backgroundColor(
                if (isHovered) rgba(239, 68, 68, 0.1) else Colors.Transparent
            )
            .transition(Transition.of("all", 200.ms))
            .cursor(Cursor.Pointer)
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false },
        contentAlignment = Alignment.Center
    ) {
        IconButton(onClick) {
            CloseIcon(
                Modifier
                    .fontSize(1.25.cssRem)
                    .color(if (isHovered) Color.rgb(239, 68, 68) else ColorMode.current.toSitePalette().brand.primary)
            )
        }
    }
}

val SideMenuSlideInAnim = Keyframes {
    from {
        Modifier.translateX(100.percent)
    }

    to {
        Modifier
    }
}

// Note: When the user closes the side menu, we don't immediately stop rendering it (at which point it would disappear
// abruptly). Instead, we start animating it out and only stop rendering it when the animation is complete.
enum class SideMenuState {
    CLOSED,
    OPEN,
    CLOSING;

    fun close() = when (this) {
        CLOSED -> CLOSED
        OPEN -> CLOSING
        CLOSING -> CLOSING
    }
}

@Composable
@Suppress("UNUSED_VALUE", "UNUSED_VARIABLE")
fun NavHeader() {
    val colorMode = ColorMode.current

    Row(
        NavHeaderStyle.toModifier()
            .backgroundColor(if (colorMode.isLight) NAV_BG_LIGHT else NAV_BG_DARK)
            .boxShadow(
                offsetX = 0.px,
                offsetY = 4.px,
                blurRadius = 20.px,
                spreadRadius = 0.px,
                color = if (colorMode.isLight) rgba(0, 0, 0, 0.08) else rgba(0, 0, 0, 0.3)
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo with hover effect
        var logoHovered by remember { mutableStateOf(false) }

        Link(
            "/",
            modifier = Modifier
                .transform { if (logoHovered) scale(1.02) else scale(1.0) }
                .transition(Transition.of("transform", 200.ms))
                .onMouseEnter { logoHovered = true }
                .onMouseLeave { logoHovered = false }
        ) {
            // Use different logo for light and dark modes
            val logoSrc = if (colorMode.isLight) "/deeksham-logo.svg" else "/deeksham-logo-dark.svg"
            Image(
                logoSrc,
                "Deeksham Logo",
                Modifier
                    .height(3.cssRem)
                    .display(DisplayStyle.Block)
            )
        }

        Spacer()

        // Desktop Navigation
        Row(
            Modifier
                .gap(0.5.cssRem)
                .displayIfAtLeast(Breakpoint.MD),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MenuItems()

            // Vertical divider
            Box(
                Modifier
                    .width(1.px)
                    .height(24.px)
                    .backgroundColor(if (colorMode.isLight) rgba(0, 0, 0, 0.1) else rgba(255, 255, 255, 0.1))
                    .margin(leftRight = 0.5.cssRem)
            )

            ColorModeButton()
        }

        // Mobile Navigation
        Row(
            Modifier
                .fontSize(1.5.cssRem)
                .gap(0.5.cssRem)
                .displayUntil(Breakpoint.MD),
            verticalAlignment = Alignment.CenterVertically
        ) {
            var menuState by remember { mutableStateOf(SideMenuState.CLOSED) }

            ColorModeButton()
            HamburgerButton(onClick = { menuState = SideMenuState.OPEN })

            if (menuState != SideMenuState.CLOSED) {
                SideMenu(
                    menuState,
                    close = { menuState = menuState.close() },
                    onAnimationEnd = { if (menuState == SideMenuState.CLOSING) menuState = SideMenuState.CLOSED }
                )
            }
        }
    }
}

@Composable
private fun SideMenu(menuState: SideMenuState, close: () -> Unit, onAnimationEnd: () -> Unit) {
    val colorMode = ColorMode.current

    Overlay(
        Modifier
            .setVariable(OverlayVars.BackgroundColor, rgba(0, 0, 0, 0.5))
            .onClick { close() }
    ) {
        key(menuState) { // Force recompute animation parameters when close button is clicked
            Column(
                Modifier
                    .fillMaxHeight()
                    .width(clamp(14.cssRem, 75.percent, 18.cssRem))
                    .align(Alignment.CenterEnd)
                    .padding(top = 1.cssRem, leftRight = 1.5.cssRem, bottom = 2.cssRem)
                    .gap(1.cssRem)
                    .backgroundColor(if (colorMode.isLight) NAV_BG_LIGHT else NAV_BG_DARK)
                    .boxShadow(
                        offsetX = (-10).px,
                        offsetY = 0.px,
                        blurRadius = 40.px,
                        spreadRadius = 0.px,
                        color = rgba(0, 0, 0, 0.2)
                    )
                    .animation(
                        SideMenuSlideInAnim.toAnimation(
                            duration = 250.ms,
                            timingFunction = if (menuState == SideMenuState.OPEN) AnimationTimingFunction.EaseOut else AnimationTimingFunction.EaseIn,
                            direction = if (menuState == SideMenuState.OPEN) AnimationDirection.Normal else AnimationDirection.Reverse,
                            fillMode = AnimationFillMode.Forwards
                        )
                    )
                    .borderRadius(topLeft = 1.5.cssRem, bottomLeft = 1.5.cssRem)
                    .onClick { it.stopPropagation() }
                    .onAnimationEnd { onAnimationEnd() },
                horizontalAlignment = Alignment.End
            ) {
                // Close button row
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Mobile logo - switch based on color mode
                    val logoSrc = if (colorMode.isLight) "/deeksham-logo.svg" else "/deeksham-logo-dark.svg"
                    Image(
                        logoSrc,
                        "Deeksham Logo",
                        Modifier.height(2.cssRem)
                    )
                    Spacer()
                    CloseButton(onClick = { close() })
                }

                // Divider
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(1.px)
                        .backgroundColor(if (colorMode.isLight) rgba(0, 0, 0, 0.08) else rgba(255, 255, 255, 0.08))
                        .margin(topBottom = 0.5.cssRem)
                )

                // Menu items
                Column(
                    Modifier
                        .fillMaxWidth()
                        .gap(0.75.cssRem)
                        .fontSize(1.1.cssRem),
                    horizontalAlignment = Alignment.Start
                ) {
                    MobileMenuItems(close)
                }
            }
        }
    }
}

@Composable
private fun MobileMenuItems(onItemClick: () -> Unit) {
    val ctx = rememberPageContext()
    val currentPath = ctx.route.path

    MobileNavLink("/", "🏠", "Home", isActive = currentPath == "/", onClick = onItemClick)
    MobileNavLink("/about", "ℹ️", "About", isActive = currentPath == "/about", onClick = onItemClick)
    MobileNavLink("/courses", "📚", "Courses", isActive = currentPath.startsWith("/courses"), onClick = onItemClick)
    MobileNavLink("/faculty", "👨‍🏫", "Faculty", isActive = currentPath == "/faculty", onClick = onItemClick)
    MobileNavLink("/admissions", "📝", "Admissions", isActive = currentPath == "/admissions", onClick = onItemClick)
    MobileNavLink("/infrastructure", "🏛️", "Infrastructure", isActive = currentPath == "/infrastructure", onClick = onItemClick)
    MobileNavLink("/gallery", "🖼️", "Gallery", isActive = currentPath == "/gallery", onClick = onItemClick)
    MobileNavLink("/events", "🎉", "Events", isActive = currentPath == "/events", onClick = onItemClick)
    MobileNavLink("/placements", "💼", "Placements", isActive = currentPath == "/placements", onClick = onItemClick)
    MobileNavLink("/contact", "📞", "Contact", isActive = currentPath == "/contact", onClick = onItemClick)
}

@Composable
private fun MobileNavLink(
    path: String,
    icon: String,
    text: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    var isHovered by remember { mutableStateOf(false) }
    val colorMode = ColorMode.current

    val textColor = when {
        isActive -> NAV_PRIMARY_LIGHT
        colorMode.isLight -> NAV_TEXT_DARK
        else -> Colors.White
    }

    val bgColor = when {
        isActive -> if (colorMode.isLight) rgba(59, 130, 246, 0.1) else rgba(59, 130, 246, 0.15)
        isHovered -> if (colorMode.isLight) rgba(59, 130, 246, 0.05) else rgba(59, 130, 246, 0.1)
        else -> Colors.Transparent
    }

    Link(
        path,
        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
        modifier = Modifier
            .fillMaxWidth()
            .padding(topBottom = 0.75.cssRem, leftRight = 1.cssRem)
            .borderRadius(12.px)
            .backgroundColor(bgColor)
            .transition(Transition.of("all", 200.ms))
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false }
            .onClick { onClick() }
    ) {
        Row(
            Modifier.gap(0.75.cssRem),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpanText(icon, Modifier.fontSize(1.25.cssRem))
            SpanText(
                text,
                Modifier
                    .color(textColor)
                    .fontWeight(if (isActive) FontWeight.SemiBold else FontWeight.Medium)
            )

            if (isActive) {
                Spacer()
                Box(
                    Modifier
                        .width(4.px)
                        .height(4.px)
                        .borderRadius(50.percent)
                        .backgroundColor(NAV_ACCENT)
                )
            }
        }
    }
}
