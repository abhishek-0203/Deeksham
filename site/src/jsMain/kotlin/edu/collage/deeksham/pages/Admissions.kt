package edu.collage.deeksham.pages

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.css.TransitionTimingFunction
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
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.toSitePalette
import edu.collage.deeksham.utils.*

val AdmissionSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = 4.cssRem, leftRight = 2.cssRem)
            .maxWidth(1400.px)
    }
}

val FormCardStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(2.cssRem)
            .borderRadius(16.px)
            .cardShadow()
            .transition(Transition.of("transform", 0.3.s, TransitionTimingFunction.Ease))
            .transition(Transition.of("box-shadow", 0.3.s, TransitionTimingFunction.Ease))
    }
    Breakpoint.MD {
        Modifier.padding(2.5.cssRem)
    }
}

val ProcessStepCardStyle = CssStyle {
    base {
        Modifier
            .padding(2.cssRem)
            .borderRadius(16.px)
            .cardShadow()
            .textCenter()
            .position(Position.Relative)
            .transition(Transition.of("transform", 0.3.s, TransitionTimingFunction.Ease))
            .transition(Transition.of("box-shadow", 0.3.s, TransitionTimingFunction.Ease))
    }
    hover {
        Modifier
            .translateY((-8).px)
            .boxShadow(
                offsetX = 0.px,
                offsetY = 12.px,
                blurRadius = 24.px,
                spreadRadius = 0.px,
                color = rgba(0, 0, 0, 0.15)
            )
    }
}

val ProcessStepStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(1.5.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
            .fillMaxWidth()
    }
    Breakpoint.SM {
        Modifier
            .gap(2.cssRem)
            .gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(4) { size(1.fr) } }
    }
}

val StatCardStyle = CssStyle {
    base {
        Modifier
            .padding(2.cssRem)
            .borderRadius(16.px)
            .textCenter()
            .transition(Transition.of("transform", 0.3.s, TransitionTimingFunction.Ease))
    }
    hover {
        Modifier.translateY((-4).px)
    }
}

val DocumentItemStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(1.cssRem)
            .padding(1.cssRem)
            .borderRadius(12.px)
            .transition(Transition.of("background-color", 0.2.s, TransitionTimingFunction.Ease))
    }
    hover {
        Modifier.backgroundColor(rgba(60, 131, 239, 0.08))
    }
}

val FaqItemStyle = CssStyle {
    base {
        Modifier
            .padding(1.5.cssRem)
            .borderRadius(12.px)
            .cardShadow()
            .transition(Transition.of("box-shadow", 0.3.s, TransitionTimingFunction.Ease))
    }
    hover {
        Modifier.boxShadow(
            offsetX = 0.px,
            offsetY = 8.px,
            blurRadius = 20.px,
            spreadRadius = 0.px,
            color = rgba(0, 0, 0, 0.12)
        )
    }
}

val StatsGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(1.5.cssRem)
            .gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(4) { size(1.fr) } }
    }
}


@InitRoute
fun initAdmissionsPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Admissions"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
@Suppress("UNUSED_VARIABLE")
fun AdmissionsPage() {
    @Suppress("UNUSED_VALUE")
    var name by remember { mutableStateOf("") }
    @Suppress("UNUSED_VALUE")
    var email by remember { mutableStateOf("") }
    @Suppress("UNUSED_VALUE")
    var phone by remember { mutableStateOf("") }
    @Suppress("UNUSED_VALUE")
    var course by remember { mutableStateOf("") }
    @Suppress("UNUSED_VALUE")
    var message by remember { mutableStateOf("") }
    var submitStatus by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxWidth().gap(0.cssRem)) {
        // Enhanced Gradient Hero Section
        Box(
            Modifier
                .fillMaxWidth()
                .minHeight(550.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(66, 135, 245),
                        to = rgb(99, 102, 241)
                    )
                )
                .position(Position.Relative)
                .overflow(Overflow.Hidden)
        ) {
            // Decorative circles
            Box(
                Modifier
                    .position(Position.Absolute)
                    .top(10.percent)
                    .left(5.percent)
                    .size(300.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.1))
            )

            Box(
                Modifier
                    .position(Position.Absolute)
                    .bottom(15.percent)
                    .right(8.percent)
                    .size(200.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.08))
            )

            // Additional decorative elements
            Box(
                Modifier
                    .position(Position.Absolute)
                    .top(60.percent)
                    .left(15.percent)
                    .size(120.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.05))
            )

            Box(
                Modifier
                    .position(Position.Absolute)
                    .top(20.percent)
                    .right(20.percent)
                    .size(80.px)
                    .borderRadius(50.percent)
                    .backgroundColor(rgba(255, 255, 255, 0.12))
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
                // Admission Open Badge
                Div(
                    Modifier
                        .backgroundColor(rgba(255, 255, 255, 0.2))
                        .padding(leftRight = 1.5.cssRem, topBottom = 0.5.cssRem)
                        .borderRadius(50.px)
                        .toAttrs()
                ) {
                    SpanText(
                        "🎓 Admissions Open",
                        Modifier.fontSize(1.cssRem).fontWeightSemiBold().color(Colors.White)
                    )
                }

                // Icon Badge
                Box(
                    Modifier
                        .size(120.px)
                        .borderRadius(50.percent)
                        .backgroundColor(rgba(255, 255, 255, 0.2))
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .boxShadow(
                            offsetX = 0.px,
                            offsetY = 8.px,
                            blurRadius = 32.px,
                            color = rgba(0, 0, 0, 0.2)
                        )
                ) {
                    SpanText(
                        "📝",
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
                    Text("Admissions 2025-26")
                }

                P(attrs = Modifier
                    .fontSize(1.3.cssRem)
                    .color(Colors.White.copyf(alpha = 0.95f))
                    .textAlign(TextAlign.Center)
                    .maxWidth(800.px)
                    .lineHeight(1.7)
                    .margin(0.px)
                    .toAttrs()
                ) {
                    Text("Begin your journey to excellence. Join a community of innovators, leaders, and changemakers. Shape your future with us.")
                }

                // CTA Buttons
                Row(
                    Modifier.gap(1.cssRem).flexWrap(FlexWrap.Wrap).justifyContent(JustifyContent.Center),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            kotlinx.browser.document.getElementById("enquiry-form")?.scrollIntoView(
                                js("{ behavior: 'smooth', block: 'start' }")
                            )
                        },
                        Modifier
                            .padding(topBottom = 1.cssRem, leftRight = 2.cssRem)
                            .fontSize(1.1.cssRem)
                            .borderRadius(50.px)
                            .backgroundColor(Colors.White)
                            .color(rgb(66, 135, 245))
                            .fontWeightBold()
                            .cursor(Cursor.Pointer)
                            .boxShadow(
                                offsetX = 0.px,
                                offsetY = 4.px,
                                blurRadius = 16.px,
                                color = rgba(0, 0, 0, 0.2)
                            )
                    ) {
                        Text("Apply Now")
                    }

                    Button(
                        onClick = { },
                        Modifier
                            .padding(topBottom = 1.cssRem, leftRight = 2.cssRem)
                            .fontSize(1.1.cssRem)
                            .borderRadius(50.px)
                            .backgroundColor(Colors.Transparent)
                            .border(2.px, LineStyle.Solid, Colors.White)
                            .color(Colors.White)
                            .fontWeightBold()
                            .cursor(Cursor.Pointer)
                    ) {
                        Text("Download Brochure")
                    }
                }
            }
        }

        // Statistics Section
        Box(
            Modifier
                .fillMaxWidth()
                .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
                .padding(topBottom = 3.cssRem),
            contentAlignment = Alignment.Center
        ) {
            Div(
                StatsGridStyle.toModifier()
                    .maxWidth(1200.px)
                    .padding(leftRight = 2.cssRem)
                    .toAttrs()
            ) {
                StatCard("5000+", "Students Enrolled", "👨‍🎓")
                StatCard("50+", "Programs Offered", "📚")
                StatCard("95%", "Placement Rate", "💼")
                StatCard("100+", "Faculty Members", "👩‍🏫")
            }
        }
        Div(AdmissionSectionStyle.toModifier().toAttrs()) {
            Column(Modifier.fillMaxWidth().gap(5.cssRem)) {
                // Admission Process
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Simple Admission Process")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Follow these easy steps to join our esteemed institution and start your academic journey.")
                    }

                    Div(ProcessStepStyle.toModifier().toAttrs()) {
                        ProcessStep("1", "📋", "Apply Online", "Fill out the online application form with required details")
                        ProcessStep("2", "📄", "Document Submission", "Submit necessary documents for verification")
                        ProcessStep("3", "✍️", "Entrance Test", "Appear for entrance examination (if applicable)")
                        ProcessStep("4", "🎉", "Admission", "Complete the admission process and join us")
                    }
                }

                // Important Dates
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Important Dates")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Mark your calendar with these important admission milestones.")
                    }

                    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).maxWidth(800.px).toAttrs()) {
                        Column(Modifier.gap(0.cssRem)) {
                            DateItem("📅", "Application Start Date", "January 15, 2025", true)
                            DateItem("⏰", "Application End Date", "June 30, 2025", false)
                            DateItem("📝", "Entrance Exam", "July 15, 2025", false)
                            DateItem("📊", "Result Declaration", "July 25, 2025", false)
                            DateItem("🎓", "Admission Process", "August 1-15, 2025", false)
                            DateItem("📚", "Classes Commence", "August 20, 2025", false)
                        }
                    }
                }

                // Eligibility Criteria
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Eligibility Criteria")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Check the requirements for your desired program before applying.")
                    }

                    Div(
                        Modifier
                            .display(DisplayStyle.Grid)
                            .gap(2.cssRem)
                            .fillMaxWidth()
                            .gridTemplateColumns {
                                repeat(autoFit) {
                                    minmax(300.px, 1.fr)
                                }
                            }
                            .toAttrs()
                    ) {
                        EligibilityCard(
                            "🎓",
                            "Undergraduate Programs",
                            listOf(
                                "10+2 or equivalent from recognized board",
                                "Minimum 50% aggregate marks",
                                "Valid entrance exam score (if applicable)"
                            )
                        )
                        EligibilityCard(
                            "📖",
                            "Postgraduate Programs",
                            listOf(
                                "Bachelor's degree from recognized university",
                                "Minimum 55% aggregate marks",
                                "Valid entrance exam score (if applicable)"
                            )
                        )
                        EligibilityCard(
                            "📋",
                            "Diploma Programs",
                            listOf(
                                "10th standard from recognized board",
                                "Minimum 45% aggregate marks",
                                "Age: 16 years and above"
                            )
                        )
                    }
                }

                // Documents Required
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Documents Required")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Keep these documents ready before starting your application.")
                    }

                    Div(
                        Modifier
                            .display(DisplayStyle.Grid)
                            .gap(1.cssRem)
                            .fillMaxWidth()
                            .maxWidth(1000.px)
                            .gridTemplateColumns {
                                repeat(autoFit) {
                                    minmax(280.px, 1.fr)
                                }
                            }
                            .toAttrs()
                    ) {
                        DocumentItem("📸", "Recent passport-size photographs (4 copies)")
                        DocumentItem("📃", "Mark sheets of 10th and 12th (or equivalent)")
                        DocumentItem("📜", "Transfer Certificate from last institution")
                        DocumentItem("✅", "Character Certificate")
                        DocumentItem("🏛️", "Caste Certificate (if applicable)")
                        DocumentItem("🪪", "Aadhar Card / ID Proof")
                        DocumentItem("💰", "Income Certificate (for scholarship applicants)")
                        DocumentItem("🎖️", "Migration Certificate (if applicable)")
                    }
                }

                // Online Enquiry Form
                Column(
                    Modifier
                        .fillMaxWidth()
                        .gap(2.cssRem)
                        .id("enquiry-form"),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Admission Enquiry Form")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Fill out this form and our admissions team will get back to you within 24 hours.")
                    }

                    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).maxWidth(900.px).toAttrs()) {
                        Column(Modifier.gap(2.cssRem)) {
                            // Name
                            Label(forId = "name") {
                                SpanText("Full Name *", Modifier.fontWeightMedium().fontSize(1.cssRem))
                            }
                            Input(
                                InputType.Text,
                                attrs = Modifier
                                    .id("name")
                                    .fillMaxWidth()
                                    .padding(0.8.cssRem)
                                    .borderRadius(8.px)
                                    .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                                    .fontSize(1.cssRem)
                                    .toAttrs {
                                        attr("required", "")
                                        value(name)
                                        onInput { event -> name = event.value }
                                    }
                            )

                            // Email
                            Label(forId = "email") {
                                SpanText("Email Address *", Modifier.fontWeightMedium().fontSize(1.cssRem))
                            }
                            Input(
                                InputType.Email,
                                attrs = Modifier
                                    .id("email")
                                    .fillMaxWidth()
                                    .padding(0.8.cssRem)
                                    .borderRadius(8.px)
                                    .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                                    .fontSize(1.cssRem)
                                    .toAttrs {
                                        attr("required", "")
                                        value(email)
                                        onInput { event -> email = event.value }
                                    }
                            )

                            // Phone
                            Label(forId = "phone") {
                                SpanText("Phone Number *", Modifier.fontWeightMedium().fontSize(1.cssRem))
                            }
                            Input(
                                InputType.Tel,
                                attrs = Modifier
                                    .id("phone")
                                    .fillMaxWidth()
                                    .padding(0.8.cssRem)
                                    .borderRadius(8.px)
                                    .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                                    .fontSize(1.cssRem)
                                    .toAttrs {
                                        attr("required", "")
                                        value(phone)
                                        onInput { event -> phone = event.value }
                                    }
                            )

                            // Course
                            Label(forId = "course") {
                                SpanText("Course Interested In *", Modifier.fontWeightMedium().fontSize(1.cssRem))
                            }
                            Select(
                                attrs = Modifier
                                    .id("course")
                                    .fillMaxWidth()
                                    .padding(0.8.cssRem)
                                    .borderRadius(8.px)
                                    .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                                    .fontSize(1.cssRem)
                                    .toAttrs {
                                        attr("required", "")
                                        onChange { event -> course = event.value ?: "" }
                                    }
                            ) {
                                Option("", attrs = { attr("disabled", "") }) { Text("Select a course") }
                                Option("btech-cse") { Text("B.Tech - Computer Science") }
                                Option("btech-ece") { Text("B.Tech - Electronics & Communication") }
                                Option("btech-me") { Text("B.Tech - Mechanical Engineering") }
                                Option("mba") { Text("MBA") }
                                Option("mca") { Text("MCA") }
                                Option("bcom") { Text("B.Com") }
                                Option("bba") { Text("BBA") }
                            }

                            // Message
                            Label(forId = "message") {
                                SpanText("Message (Optional)", Modifier.fontWeightMedium().fontSize(1.cssRem))
                            }
                            TextArea(
                                attrs = Modifier
                                    .id("message")
                                    .fillMaxWidth()
                                    .padding(0.8.cssRem)
                                    .borderRadius(8.px)
                                    .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                                    .fontSize(1.cssRem)
                                    .height(120.px)
                                    .toAttrs {
                                        value(message)
                                        onInput { event -> message = event.value }
                                    }
                            )

                            // Submit Button
                            Button(
                                onClick = {
                                    submitStatus = "Thank you! We will contact you soon."
                                    name = ""
                                    email = ""
                                    phone = ""
                                    course = ""
                                    message = ""
                                },
                                Modifier
                                    .fillMaxWidth()
                                    .padding(1.cssRem, 1.5.cssRem)
                                    .fontSize(1.1.cssRem)
                                    .borderRadius(8.px)
                                    .backgroundColor(ColorMode.current.toSitePalette().brand.primary)
                                    .color(rgba(255, 255, 255, 1.0))
                                    .cursor(Cursor.Pointer)
                            ) {
                                Text("Submit Enquiry")
                            }

                            // Status Message
                            if (submitStatus != null) {
                                Div(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(1.cssRem)
                                        .borderRadius(8.px)
                                        .backgroundColor(rgba(76, 175, 80, 0.15))
                                        .color(rgba(76, 175, 80, 1.0))
                                        .toAttrs()
                                ) {
                                    SpanText(submitStatus!!)
                                }
                            }
                        }
                    }
                }

                // Frequently Asked Questions
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Frequently Asked Questions")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Find answers to common queries about admissions.")
                    }

                    Column(Modifier.fillMaxWidth().maxWidth(900.px).gap(1.cssRem)) {
                        FaqItem(
                            "What is the application fee?",
                            "The application fee is ₹500 for general category and ₹250 for SC/ST/OBC candidates. Payment can be made online through credit/debit card, net banking, or UPI."
                        )
                        FaqItem(
                            "Can I apply for multiple courses?",
                            "Yes, you can apply for up to 3 courses in a single application. Preference order will be considered during admission."
                        )
                        FaqItem(
                            "Is there a hostel facility available?",
                            "Yes, we have separate hostel facilities for boys and girls with modern amenities, 24/7 security, and mess facilities."
                        )
                        FaqItem(
                            "What scholarships are available?",
                            "We offer merit-based scholarships, need-based financial aid, sports scholarships, and government scheme benefits for eligible students."
                        )
                        FaqItem(
                            "How can I track my application status?",
                            "You can track your application status by logging into the admission portal with your application number and registered email/phone."
                        )
                    }
                }

                // Contact Information
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Contact Admissions Office")
                    }

                    P(attrs = Modifier
                        .fontSize(1.1.cssRem)
                        .textCenter()
                        .maxWidth(700.px)
                        .opacity(0.8)
                        .margin(0.px)
                        .lineHeight(1.6)
                        .toAttrs()
                    ) {
                        Text("Have questions? Our admissions team is here to help you.")
                    }

                    Div(
                        Modifier
                            .display(DisplayStyle.Grid)
                            .gap(1.5.cssRem)
                            .fillMaxWidth()
                            .maxWidth(1000.px)
                            .gridTemplateColumns {
                                repeat(autoFit) {
                                    minmax(240.px, 1.fr)
                                }
                            }
                            .toAttrs()
                    ) {
                        ContactCard("📞", "Phone", "+91 123 456 7890", "+91 987 654 3210")
                        ContactCard("📧", "Email", "admissions@deeksham.edu.in", "info@deeksham.edu.in")
                        ContactCard("🕐", "Office Hours", "Mon-Fri: 9AM - 5PM", "Sat: 9AM - 1PM")
                        ContactCard("📍", "Address", "Deeksham College", "Education City, India - 123456")
                    }
                }
            }
        }
    }
}

@Composable
fun ProcessStep(number: String, icon: String, title: String, description: String) {
    Column(
        ProcessStepCardStyle.toModifier()
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Step number badge
        Box(
            Modifier
                .position(Position.Absolute)
                .top((-12).px)
                .left(50.percent)
                .translateX((-50).percent)
                .padding(leftRight = 0.8.cssRem, topBottom = 0.3.cssRem)
                .borderRadius(50.px)
                .backgroundColor(ColorMode.current.toSitePalette().brand.primary)
                .color(Colors.White)
                .fontSize(0.9.cssRem)
                .fontWeightBold()
        ) {
            SpanText("Step $number")
        }

        // Icon
        Div(
            Modifier
                .width(70.px)
                .height(70.px)
                .borderRadius(50.percent)
                .backgroundColor(ColorMode.current.toSitePalette().brand.primary.toRgb().copyf(alpha = 0.1f))
                .display(DisplayStyle.Flex)
                .alignItems(AlignItems.Center)
                .justifyContent(JustifyContent.Center)
                .margin(top = 1.cssRem)
                .toAttrs()
        ) {
            SpanText(icon, Modifier.fontSize(2.cssRem))
        }

        H3(attrs = Modifier.fontSize(1.3.cssRem).margin(0.px).fontWeightBold().toAttrs()) {
            Text(title)
        }
        P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.7).margin(0.px).lineHeight(1.5).toAttrs()) {
            Text(description)
        }
    }
}

@Composable
fun DateItem(icon: String, label: String, date: String, isHighlighted: Boolean) {
    Div(
        Modifier
            .display(DisplayStyle.Flex)
            .justifyContent(JustifyContent.SpaceBetween)
            .alignItems(AlignItems.Center)
            .flexWrap(FlexWrap.Wrap)
            .gap(1.cssRem)
            .padding(1.cssRem)
            .borderRadius(12.px)
            .backgroundColor(
                if (isHighlighted) ColorMode.current.toSitePalette().brand.primary.toRgb().copyf(alpha = 0.1f)
                else Colors.Transparent
            )
            .toAttrs()
    ) {
        Row(Modifier.gap(0.8.cssRem).alignItems(AlignItems.Center)) {
            SpanText(icon, Modifier.fontSize(1.5.cssRem))
            SpanText(label, Modifier.fontSize(1.1.cssRem).fontWeightSemiBold())
        }
        SpanText(
            date,
            Modifier
                .fontSize(1.1.cssRem)
                .fontWeightBold()
                .color(ColorMode.current.toSitePalette().brand.primary)
        )
    }
}

@Composable
fun EligibilityCard(icon: String, title: String, criteria: List<String>) {
    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
        Column(Modifier.gap(1.cssRem)) {
            Row(Modifier.gap(0.8.cssRem).alignItems(AlignItems.Center)) {
                Div(
                    Modifier
                        .width(50.px)
                        .height(50.px)
                        .borderRadius(12.px)
                        .backgroundColor(ColorMode.current.toSitePalette().brand.primary.toRgb().copyf(alpha = 0.1f))
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .toAttrs()
                ) {
                    SpanText(icon, Modifier.fontSize(1.8.cssRem))
                }
                H3(attrs = Modifier.fontSize(1.4.cssRem).margin(0.px).color(ColorMode.current.toSitePalette().brand.primary).toAttrs()) {
                    Text(title)
                }
            }
            Ul(attrs = Modifier.fontSize(1.cssRem).lineHeight(1.8).margin(0.px).padding(left = 1.5.cssRem).toAttrs()) {
                criteria.forEach { criterion ->
                    Li(Modifier.padding(topBottom = 0.3.cssRem).toAttrs()) { Text(criterion) }
                }
            }
        }
    }
}

@Composable
fun ContactItem(icon: String, label: String, value: String) {
    Row(Modifier.gap(1.cssRem).padding(0.5.cssRem), verticalAlignment = Alignment.Top) {
        SpanText(icon, Modifier.fontSize(1.5.cssRem))
        Column(Modifier.gap(0.3.cssRem)) {
            SpanText(label, Modifier.fontWeightSemiBold().fontSize(1.1.cssRem))
            SpanText(value, Modifier.opacity(0.8).fontSize(1.cssRem))
        }
    }
}

@Composable
fun ContactCard(icon: String, label: String, line1: String, line2: String) {
    Div(
        FormCardStyle.toModifier()
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .textCenter()
            .toAttrs()
    ) {
        Column(Modifier.gap(1.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
            Div(
                Modifier
                    .size(60.px)
                    .borderRadius(50.percent)
                    .backgroundColor(ColorMode.current.toSitePalette().brand.primary.toRgb().copyf(alpha = 0.1f))
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .toAttrs()
            ) {
                SpanText(icon, Modifier.fontSize(2.cssRem))
            }
            SpanText(label, Modifier.fontWeightBold().fontSize(1.2.cssRem))
            Column(Modifier.gap(0.2.cssRem)) {
                SpanText(line1, Modifier.opacity(0.8).fontSize(0.95.cssRem))
                SpanText(line2, Modifier.opacity(0.8).fontSize(0.95.cssRem))
            }
        }
    }
}

@Composable
fun StatCard(number: String, label: String, icon: String) {
    Div(
        StatCardStyle.toModifier()
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cardShadow()
            .toAttrs()
    ) {
        Column(Modifier.gap(0.5.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
            SpanText(icon, Modifier.fontSize(2.5.cssRem))
            SpanText(
                number,
                Modifier
                    .fontSize(2.2.cssRem)
                    .fontWeightBold()
                    .color(ColorMode.current.toSitePalette().brand.primary)
            )
            SpanText(label, Modifier.fontSize(1.cssRem).opacity(0.8))
        }
    }
}

@Composable
fun DocumentItem(icon: String, text: String) {
    Div(
        DocumentItemStyle.toModifier()
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cardShadow()
            .toAttrs()
    ) {
        Row(Modifier.gap(1.cssRem).alignItems(AlignItems.Center)) {
            Div(
                Modifier
                    .size(40.px)
                    .borderRadius(10.px)
                    .backgroundColor(ColorMode.current.toSitePalette().brand.primary.toRgb().copyf(alpha = 0.1f))
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .flexShrink(0)
                    .toAttrs()
            ) {
                SpanText(icon, Modifier.fontSize(1.3.cssRem))
            }
            SpanText(text, Modifier.fontSize(1.cssRem).lineHeight(1.5))
        }
    }
}

@Composable
fun FaqItem(question: String, answer: String) {
    var isExpanded by remember { mutableStateOf(false) }

    Div(
        FaqItemStyle.toModifier()
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cursor(Cursor.Pointer)
            .onClick { isExpanded = !isExpanded }
            .toAttrs()
    ) {
        Column(Modifier.gap(1.cssRem)) {
            Row(
                Modifier.justifyContent(JustifyContent.SpaceBetween).alignItems(AlignItems.Center),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    question,
                    Modifier
                        .fontSize(1.1.cssRem)
                        .fontWeightSemiBold()
                        .flex(1)
                )
                SpanText(
                    if (isExpanded) "−" else "+",
                    Modifier
                        .fontSize(1.5.cssRem)
                        .fontWeightBold()
                        .color(ColorMode.current.toSitePalette().brand.primary)
                )
            }
            if (isExpanded) {
                P(attrs = Modifier
                    .fontSize(1.cssRem)
                    .opacity(0.8)
                    .margin(0.px)
                    .lineHeight(1.6)
                    .toAttrs()
                ) {
                    Text(answer)
                }
            }
        }
    }
}

@Composable
fun FormField(
    label: String,
    fieldId: String,
    inputType: InputType<String>,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(Modifier.gap(0.5.cssRem)) {
        Label(forId = fieldId) {
            SpanText(label, Modifier.fontWeightMedium().fontSize(1.cssRem))
        }
        Input(
            inputType,
            attrs = Modifier
                .id(fieldId)
                .fillMaxWidth()
                .padding(0.8.cssRem)
                .borderRadius(8.px)
                .border(width = 1.px, style = LineStyle.Solid, color = rgba(200, 200, 200, 1.0))
                .fontSize(1.cssRem)
                .toAttrs {
                    attr("required", "")
                    value(value)
                    onInput { event -> onValueChange(event.value) }
                }
        )
    }
}
