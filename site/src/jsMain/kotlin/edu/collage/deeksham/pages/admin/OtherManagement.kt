package edu.collage.deeksham.pages.admin

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.attributes.InputType
import edu.collage.deeksham.models.*

@Composable
fun AdmissionsManagement() {
    var admissionsList by remember {
        mutableStateOf(listOf(
            AdmissionEnquiry(
                name = "Rahul Sharma",
                email = "rahul@example.com",
                phone = "+91-9876543210",
                course = "B.Tech Computer Science",
                message = "Interested in admission for 2024",
                timestamp = "2024-03-10 10:30 AM"
            ),
            AdmissionEnquiry(
                name = "Priya Singh",
                email = "priya@example.com",
                phone = "+91-9876543211",
                course = "MBA",
                message = "Want to know about scholarship options",
                timestamp = "2024-03-11 02:15 PM"
            )
        ))
    }

    val colorMode = ColorMode.current

    Column(Modifier.fillMaxWidth()) {
        H2(
            attrs = Modifier
                .margin(bottom = 30.px)
                .fontSize(32.px)
                .fontWeight(FontWeight.Bold)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text("Admission Enquiries")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(16.px)
        ) {
            admissionsList.forEach { admission ->
                AdmissionCard(admission)
            }
        }
    }
}

@Composable
fun AdmissionCard(admission: AdmissionEnquiry) {
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .fillMaxWidth()
            .padding(20.px)
            .borderRadius(12.px)
            .themeSurface(colorMode)
            .themeShadow(colorMode)
            .toAttrs()
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .gap(10.px)
        ) {
            Row(
                Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                H4(
                    attrs = Modifier
                        .flexGrow(1)
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Bold)
                        .themeText(colorMode)
                        .toAttrs()
                ) {
                    Text(admission.name)
                }

                Span(
                    attrs = Modifier
                        .fontSize(12.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text(admission.timestamp)
                }
            }

            P(
                attrs = Modifier
                    .fontSize(14.px)
                    .themeTextSecondary(colorMode)
                    .toAttrs()
            ) {
                Text("Email: ${admission.email}")
            }

            P(
                attrs = Modifier
                    .fontSize(14.px)
                    .themeTextSecondary(colorMode)
                    .toAttrs()
            ) {
                Text("Phone: ${admission.phone}")
            }

            P(
                attrs = Modifier
                    .fontSize(14.px)
                    .themeTextSecondary(colorMode)
                    .toAttrs()
            ) {
                Text("Course: ${admission.course}")
            }

            P(
                attrs = Modifier
                    .fontSize(14.px)
                    .padding(top = 10.px)
                    .themeText(colorMode)
                    .toAttrs()
            ) {
                Text(admission.message)
            }
        }
    }
}

@Composable
fun CoursesManagement() {
    var coursesList by remember {
        mutableStateOf(listOf(
            Course(
                slug = "btech-cs",
                title = "B.Tech Computer Science",
                summary = "Bachelor of Technology in Computer Science",
                description = "A comprehensive program covering all aspects of computer science",
                duration = "4 years",
                eligibility = "10+2 with Physics, Chemistry, and Mathematics"
            ),
            Course(
                slug = "mba",
                title = "MBA",
                summary = "Master of Business Administration",
                description = "Advanced business management program",
                duration = "2 years",
                eligibility = "Bachelor's degree in any discipline"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingCourse by remember { mutableStateOf<Course?>(null) }
    val colorMode = ColorMode.current

    Column(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .margin(bottom = 30.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            H2(
                attrs = Modifier
                    .flexGrow(1)
                    .fontSize(32.px)
                    .fontWeight(FontWeight.Bold)
                    .themeText(colorMode)
                    .toAttrs()
            ) {
                Text("Courses Management")
            }

            Button(
                attrs = Modifier
                    .themeButton(colorMode, ButtonVariant.PRIMARY)
                    .fontSize(16.px)
                    .padding(10.px, 20.px)
                    .fontWeight(FontWeight.Bold)
                    .toAttrs {
                        onClick { showAddForm = true }
                    }
            ) {
                Text("+ Add Course")
            }
        }

        if (!showAddForm && editingCourse == null) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(16.px)
            ) {
                coursesList.forEach { course ->
                    CourseCard(
                        course = course,
                        onEdit = { editingCourse = it },
                        onDelete = {
                            coursesList = coursesList.filter { c -> c.slug != it.slug }
                        }
                    )
                }
            }
        }

        if (showAddForm || editingCourse != null) {
            CourseForm(
                course = editingCourse,
                onSave = { course ->
                    if (editingCourse != null) {
                        coursesList = coursesList.map {
                            if (it.slug == course.slug) course else it
                        }
                        editingCourse = null
                    } else {
                        coursesList = coursesList + course
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingCourse = null
                }
            )
        }
    }
}

@Composable
fun CourseCard(
    course: Course,
    onEdit: (Course) -> Unit,
    onDelete: (Course) -> Unit
) {
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .fillMaxWidth()
            .padding(20.px)
            .borderRadius(12.px)
            .themeSurface(colorMode)
            .themeShadow(colorMode)
            .toAttrs()
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .gap(20.px),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                Modifier
                    .flexGrow(1)
                    .gap(8.px)
            ) {
                H4(
                    attrs = Modifier
                        .fontSize(20.px)
                        .fontWeight(FontWeight.Bold)
                        .themeText(colorMode)
                        .toAttrs()
                ) {
                    Text(course.title)
                }

                course.summary?.let {
                    P(
                        attrs = Modifier
                            .fontSize(14.px)
                            .themeTextSecondary(colorMode)
                            .toAttrs()
                    ) {
                        Text(it)
                    }
                }

                course.duration?.let {
                    P(
                        attrs = Modifier
                            .fontSize(14.px)
                            .themeTextSecondary(colorMode)
                            .toAttrs()
                    ) {
                        Text("Duration: $it")
                    }
                }
            }

            Column(
                Modifier.gap(10.px)
            ) {
                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onEdit(course) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onDelete(course) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun CourseForm(
    course: Course?,
    onSave: (Course) -> Unit,
    onCancel: () -> Unit
) {
    var slug by remember { mutableStateOf(course?.slug ?: "") }
    var title by remember { mutableStateOf(course?.title ?: "") }
    var summary by remember { mutableStateOf(course?.summary ?: "") }
    var description by remember { mutableStateOf(course?.description ?: "") }
    var duration by remember { mutableStateOf(course?.duration ?: "") }
    var eligibility by remember { mutableStateOf(course?.eligibility ?: "") }
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .fillMaxWidth()
            .padding(30.px)
            .borderRadius(12.px)
            .themeSurface(colorMode)
            .themeShadow(colorMode)
            .toAttrs()
    ) {
        H3(
            attrs = Modifier
                .margin(bottom = 25.px)
                .fontSize(24.px)
                .fontWeight(FontWeight.Bold)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text(if (course != null) "Edit Course" else "Add Course")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            OtherFormField("Slug", slug) { slug = it }
            OtherFormField("Title", title) { title = it }
            OtherFormField("Summary", summary) { summary = it }
            OtherFormTextArea("Description", description) { description = it }
            OtherFormField("Duration", duration) { duration = it }
            OtherFormField("Eligibility", eligibility) { eligibility = it }

            Row(
                Modifier
                    .fillMaxWidth()
                    .gap(10.px)
                    .margin(top = 20.px)
            ) {
                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .padding(12.px, 24.px)
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .toAttrs {
                            onClick {
                                if (slug.isNotEmpty() && title.isNotEmpty()) {
                                    onSave(
                                        Course(
                                            slug = slug,
                                            title = title,
                                            summary = summary.takeIf { it.isNotEmpty() },
                                            description = description.takeIf { it.isNotEmpty() },
                                            duration = duration.takeIf { it.isNotEmpty() },
                                            eligibility = eligibility.takeIf { it.isNotEmpty() }
                                        )
                                    )
                                }
                            }
                        }
                ) {
                    Text("Save")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.SECONDARY)
                        .padding(12.px, 24.px)
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .toAttrs {
                            onClick { onCancel() }
                        }
                ) {
                    Text("Cancel")
                }
            }
        }
    }
}

@Composable
fun OtherManagement() {
    val colorMode = ColorMode.current

    Column(Modifier.fillMaxWidth()) {
        // Header
        Row(
            Modifier
                .fillMaxWidth()
                .margin(bottom = 24.px),
            verticalAlignment = Alignment.CenterVertically
        ) {
            H2(
                attrs = Modifier
                    .flexGrow(1)
                    .fontSize(32.px)
                    .fontWeight(FontWeight.Bold)
                    .themeText(colorMode)
                    .toAttrs()
            ) { Text("Other Management") }

            Button(
                attrs = Modifier
                    .themeButton(colorMode, ButtonVariant.PRIMARY)
                    .fontSize(16.px)
                    .padding(10.px, 20.px)
                    .fontWeight(FontWeight.Bold)
                    .toAttrs()
            ) { Text("+ Add Item") }
        }

        // Example card block
        Div(
            attrs = Modifier
                .fillMaxWidth()
                .padding(20.px)
                .borderRadius(12.px)
                .themeSurface(colorMode)
                .themeShadow(colorMode)
                .toAttrs()
        ) {
            H4(
                attrs = Modifier
                    .fontSize(20.px)
                    .fontWeight(FontWeight.Bold)
                    .themeText(colorMode)
                    .toAttrs()
            ) { Text("Sample Item") }

            P(
                attrs = Modifier
                    .fontSize(14.px)
                    .themeTextSecondary(colorMode)
                    .toAttrs()
            ) { Text("Secondary details shown here in dark mode with better contrast.") }

            Row(Modifier.gap(10.px).margin(top = 12.px)) {
                Button(attrs = Modifier.themeButton(colorMode, ButtonVariant.PRIMARY).padding(8.px, 16.px).toAttrs()) { Text("Edit") }
                Button(attrs = Modifier.themeButton(colorMode, ButtonVariant.DANGER).padding(8.px, 16.px).toAttrs()) { Text("Delete") }
            }
        }

        // Example form block
        Div(
            attrs = Modifier
                .fillMaxWidth()
                .margin(top = 24.px)
                .padding(24.px)
                .borderRadius(12.px)
                .themeSurface(colorMode)
                .themeShadow(colorMode)
                .toAttrs()
        ) {
            H3(
                attrs = Modifier
                    .margin(bottom = 16.px)
                    .fontSize(24.px)
                    .fontWeight(FontWeight.Bold)
                    .themeText(colorMode)
                    .toAttrs()
            ) { Text("Add / Edit Item") }

            Column(Modifier.fillMaxWidth().gap(12.px)) {
                Label(attrs = Modifier.themeText(colorMode).toAttrs()) { Text("Title") }
                Input(type = InputType.Text, attrs = Modifier.fillMaxWidth().themeInput(colorMode).toAttrs())

                Label(attrs = Modifier.themeText(colorMode).toAttrs()) { Text("Description") }
                Input(type = InputType.Text, attrs = Modifier.fillMaxWidth().themeInput(colorMode).toAttrs())

                Row(Modifier.margin(top = 12.px).gap(10.px)) {
                    Button(attrs = Modifier.themeButton(colorMode, ButtonVariant.PRIMARY).padding(10.px, 20.px).toAttrs()) { Text("Save") }
                    Button(attrs = Modifier.themeButton(colorMode, ButtonVariant.SECONDARY).padding(10.px, 20.px).toAttrs()) { Text("Cancel") }
                }
            }
        }
    }
}

@Composable
fun OtherFormField(
    label: String,
    value: String,
    type: InputType<String> = InputType.Text,
    onValueChange: (String) -> Unit
) {
    val colorMode = ColorMode.current

    Column(
        Modifier
            .fillMaxWidth()
            .gap(8.px)
    ) {
        Label(
            attrs = Modifier
                .fontSize(14.px)
                .fontWeight(FontWeight.Medium)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text(label)
        }

        Input(
            type = type,
            attrs = Modifier
                .fillMaxWidth()
                .themeInput(colorMode)
                .toAttrs {
                    value(value)
                    onInput { e -> onValueChange(e.value) }
                    attr("placeholder", "Enter $label")
                }
        )
    }
}

@Composable
fun OtherFormTextArea(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    val colorMode = ColorMode.current

    Column(
        Modifier
            .fillMaxWidth()
            .gap(8.px)
    ) {
        Label(
            attrs = Modifier
                .fontSize(14.px)
                .fontWeight(FontWeight.Medium)
                .themeText(colorMode)
                .toAttrs()
        ) {
            Text(label)
        }

        TextArea(
            attrs = Modifier
                .fillMaxWidth()
                .minHeight(100.px)
                .themeInput(colorMode)
                .toAttrs {
                    value(value)
                    onInput { e -> onValueChange(e.value) }
                    attr("placeholder", "Enter $label")
                }
        )
    }
}
