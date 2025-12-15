package edu.collage.deeksham.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.toSitePalette
import edu.collage.deeksham.utils.*

@InitRoute
fun initResearchPageSimple(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Research & Publications"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun ResearchPageSimple() {
    Column(Modifier.fillMaxWidth().gap(3.cssRem)) {
        // Hero Section
        Div(
            Modifier
                .fillMaxWidth()
                .padding(4.cssRem, 2.cssRem)
                .textCenter()
                .backgroundColor(rgba(66, 135, 245, 0.05))
                .toAttrs()
        ) {
            H1(attrs = Modifier.fontSize(3.cssRem).margin(0.px).toAttrs()) {
                Text("Research & Publications")
            }
            P(attrs = Modifier.fontSize(1.2.cssRem).maxWidth(800.px).margin(top = 1.cssRem).toAttrs()) {
                Text("Advancing knowledge through innovative research and scholarly publications")
            }
        }

        // Main Content
        Div(Modifier.fillMaxWidth().padding(3.cssRem, 2.cssRem).maxWidth(1200.px).margin(leftRight = 0.px).toAttrs()) {
            Column(Modifier.gap(3.cssRem)) {
                Div(Modifier.padding(2.cssRem).borderRadius(12.px).backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
                    H2(attrs = Modifier.fontSize(2.cssRem).margin(bottom = 1.cssRem).toAttrs()) {
                        Text("Research Focus Areas")
                    }
                    P(attrs = Modifier.fontSize(1.1.cssRem).lineHeight(1.8).toAttrs()) {
                        Text("Our faculty and students are actively engaged in cutting-edge research across multiple disciplines including Computer Science, Engineering, Business Management, and more.")
                    }
                }

                Div(Modifier.padding(2.cssRem).borderRadius(12.px).backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
                    H2(attrs = Modifier.fontSize(2.cssRem).margin(bottom = 1.cssRem).toAttrs()) {
                        Text("Publications")
                    }
                    P(attrs = Modifier.fontSize(1.1.cssRem).lineHeight(1.8).toAttrs()) {
                        Text("Our research output includes publications in international journals, conferences, and collaborative projects with industry partners.")
                    }
                }
            }
        }
    }
}

