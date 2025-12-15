package edu.collage.deeksham.utils

import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import org.jetbrains.compose.web.css.*

// CSS Auto value helper
val CSSAuto = "auto".unsafeCast<CSSNumeric>()

// Common modifiers
fun Modifier.centerHorizontally() = this.margin(leftRight = 0.px).display(DisplayStyle.Block).width(100.percent)

fun Modifier.textCenter() = this.textAlign(TextAlign.Center)

fun Modifier.fontWeightBold() = this.fontWeight(FontWeight.Bold)

fun Modifier.fontWeightSemiBold() = this.fontWeight(FontWeight.SemiBold)

fun Modifier.fontWeightMedium() = this.fontWeight(FontWeight.Medium)

fun Modifier.cursorPointer() = this.cursor(Cursor.Pointer)


// Common box shadow
fun Modifier.cardShadow() = this.boxShadow(
    offsetX = 0.px,
    offsetY = 4.px,
    blurRadius = 12.px,
    spreadRadius = 0.px,
    color = rgba(0, 0, 0, 0.1)
)


