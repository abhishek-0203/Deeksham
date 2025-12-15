package edu.collage.deeksham.pages

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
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
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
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
            .padding(topBottom = 3.cssRem, leftRight = 2.cssRem)
    }
}

val FormCardStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(2.cssRem)
            .borderRadius(12.px)
            .cardShadow()
    }
    Breakpoint.MD {
        Modifier.padding(2.5.cssRem)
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
                .minHeight(500.px)
                .backgroundImage(
                    linearGradient(
                        dir = LinearGradient.Direction.ToBottomRight,
                        from = rgb(66, 135, 245),
                        to = rgb(99, 102, 241)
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
                    .lineHeight(1.6)
                    .margin(0.px)
                    .toAttrs()
                ) {
                    Text("Begin your journey to excellence. Apply now and unlock your potential.")
                }
            }
        }
        Div(AdmissionSectionStyle.toModifier().toAttrs()) {
            Column(Modifier.fillMaxWidth().gap(4.cssRem)) {
                // Admission Process
                Column(Modifier.fillMaxWidth().gap(2.cssRem)) {
                    H2(attrs = Modifier
                        .fontSize(2.5.cssRem)
                        .fontWeight(800)
                        .textCenter()
                        .margin(0.px)
                        .color(ColorMode.current.toSitePalette().brand.primary)
                        .toAttrs()
                    ) {
                        Text("Admission Process")
                    }

                    Div(ProcessStepStyle.toModifier().toAttrs()) {
                        ProcessStep("1", "Apply Online", "Fill out the online application form with required details")
                        ProcessStep("2", "Document Submission", "Submit necessary documents for verification")
                        ProcessStep("3", "Entrance Test", "Appear for entrance examination (if applicable)")
                        ProcessStep("4", "Admission", "Complete the admission process and join us")
                    }
                }

                // Important Dates
                Column(Modifier.fillMaxWidth().gap(2.cssRem)) {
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

                    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
                        Column(Modifier.gap(1.5.cssRem)) {
                            DateItem("Application Start Date", "January 15, 2024")
                            DateItem("Application End Date", "June 30, 2024")
                            DateItem("Entrance Exam", "July 15, 2024")
                            DateItem("Result Declaration", "July 25, 2024")
                            DateItem("Admission Process", "August 1-15, 2024")
                            DateItem("Classes Commence", "August 20, 2024")
                        }
                    }
                }

                // Eligibility Criteria
                Column(Modifier.fillMaxWidth().gap(2.cssRem)) {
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

                    Div(
                        Modifier
                            .display(DisplayStyle.Grid)
                            .gap(2.cssRem)
                            .fillMaxWidth()
                            .gridTemplateColumns {
                                repeat(autoFit) {
                                    minmax(280.px, 1.fr)
                                }
                            }
                            .toAttrs()
                    ) {
                        EligibilityCard(
                            "Undergraduate Programs",
                            listOf(
                                "10+2 or equivalent from recognized board",
                                "Minimum 50% aggregate marks",
                                "Valid entrance exam score (if applicable)"
                            )
                        )
                        EligibilityCard(
                            "Postgraduate Programs",
                            listOf(
                                "Bachelor's degree from recognized university",
                                "Minimum 55% aggregate marks",
                                "Valid entrance exam score (if applicable)"
                            )
                        )
                        EligibilityCard(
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
                Column(Modifier.fillMaxWidth().gap(2.cssRem)) {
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

                    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
                        Ul(attrs = Modifier.fontSize(1.1.cssRem).lineHeight(2).margin(0.px).toAttrs()) {
                            Li { Text("Recent passport-size photographs") }
                            Li { Text("Mark sheets of 10th and 12th (or equivalent)") }
                            Li { Text("Transfer Certificate from last institution") }
                            Li { Text("Character Certificate") }
                            Li { Text("Caste Certificate (if applicable)") }
                            Li { Text("Aadhar Card / ID Proof") }
                            Li { Text("Income Certificate (for scholarship applicants)") }
                        }
                    }
                }

                // Online Enquiry Form
                Column(Modifier.fillMaxWidth().gap(2.cssRem), horizontalAlignment = Alignment.CenterHorizontally) {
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

                // Contact Information
                Column(Modifier.fillMaxWidth().gap(2.cssRem)) {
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

                    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
                        Column(Modifier.gap(2.cssRem)) {
                            ContactItem("📞", "Phone", "+91 123 456 7890, +91 987 654 3210")
                            ContactItem("📧", "Email", "admissions@deeksham.edu.in")
                            ContactItem("🕐", "Office Hours", "Mon-Fri: 9:00 AM - 5:00 PM, Sat: 9:00 AM - 1:00 PM")
                            ContactItem("📍", "Address", "Deeksham College, Education City, Knowledge Park, India - 123456")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProcessStep(number: String, title: String, description: String) {
    Column(
        Modifier
            .padding(2.cssRem)
            .borderRadius(12.px)
            .backgroundColor(ColorMode.current.toSitePalette().nearBackground)
            .cardShadow()
            .textCenter()
            .gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Div(
            Modifier
                .width(60.px)
                .height(60.px)
                .borderRadius(50.percent)
                .backgroundColor(ColorMode.current.toSitePalette().brand.primary)
                .color(rgba(255, 255, 255, 1.0))
                .fontSize(1.8.cssRem)
                .fontWeightBold()
                .display(DisplayStyle.Flex)
                .alignItems(AlignItems.Center)
                .justifyContent(JustifyContent.Center)
                .toAttrs()
        ) {
            Text(number)
        }
        H3(attrs = Modifier.fontSize(1.3.cssRem).margin(0.px).toAttrs()) {
            Text(title)
        }
        P(attrs = Modifier.fontSize(0.95.cssRem).opacity(0.8).margin(0.px).toAttrs()) {
            Text(description)
        }
    }
}

@Composable
fun DateItem(label: String, date: String) {
    Row(
        Modifier.justifyContent(JustifyContent.SpaceBetween).flexWrap(FlexWrap.Wrap).gap(1.cssRem),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SpanText(label, Modifier.fontSize(1.1.cssRem).fontWeightSemiBold())
        SpanText(date, Modifier.fontSize(1.1.cssRem).color(ColorMode.current.toSitePalette().brand.primary))
    }
}

@Composable
fun EligibilityCard(title: String, criteria: List<String>) {
    Div(FormCardStyle.toModifier().backgroundColor(ColorMode.current.toSitePalette().nearBackground).toAttrs()) {
        Column(Modifier.gap(1.cssRem)) {
            H3(attrs = Modifier.fontSize(1.5.cssRem).margin(0.px, 0.px, 1.cssRem, 0.px).color(ColorMode.current.toSitePalette().brand.primary).toAttrs()) {
                Text(title)
            }
            Ul(attrs = Modifier.fontSize(1.cssRem).lineHeight(1.8).toAttrs()) {
                criteria.forEach { criterion ->
                    Li { Text(criterion) }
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
