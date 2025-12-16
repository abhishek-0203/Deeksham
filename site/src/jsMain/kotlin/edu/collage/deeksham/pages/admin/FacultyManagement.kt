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
import edu.collage.deeksham.models.Faculty

@Composable
fun FacultyManagement() {
    var facultyList by remember {
        mutableStateOf(listOf(
            Faculty(
                id = "1",
                name = "Dr. Rajesh Kumar",
                designation = "Professor",
                department = "Computer Science",
                qualifications = listOf("Ph.D. in CS", "M.Tech"),
                specialization = "Machine Learning",
                experience = "15 years",
                email = "rajesh@deeksham.edu",
                phone = "+91-9876543210"
            ),
            Faculty(
                id = "2",
                name = "Dr. Priya Sharma",
                designation = "Associate Professor",
                department = "Electronics",
                qualifications = listOf("Ph.D. in Electronics", "M.Tech"),
                specialization = "VLSI Design",
                experience = "12 years",
                email = "priya@deeksham.edu",
                phone = "+91-9876543211"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingFaculty by remember { mutableStateOf<Faculty?>(null) }
    val colorMode = ColorMode.current

    Column(Modifier.fillMaxWidth()) {
        // Header with Add Button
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
                Text("Faculty Management")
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
                Text("+ Add Faculty")
            }
        }

        // Faculty List
        if (!showAddForm && editingFaculty == null) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(16.px)
            ) {
                facultyList.forEach { faculty ->
                    FacultyCard(
                        faculty = faculty,
                        onEdit = { editingFaculty = it },
                        onDelete = {
                            facultyList = facultyList.filter { f -> f.id != it.id }
                        }
                    )
                }
            }
        }

        // Add/Edit Form
        if (showAddForm || editingFaculty != null) {
            FacultyForm(
                faculty = editingFaculty,
                onSave = { faculty ->
                    if (editingFaculty != null) {
                        facultyList = facultyList.map {
                            if (it.id == faculty.id) faculty else it
                        }
                        editingFaculty = null
                    } else {
                        facultyList = facultyList + faculty.copy(id = (facultyList.size + 1).toString())
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingFaculty = null
                }
            )
        }
    }
}

@Composable
fun FacultyCard(
    faculty: Faculty,
    onEdit: (Faculty) -> Unit,
    onDelete: (Faculty) -> Unit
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
            // Faculty Info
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
                    Text(faculty.name)
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("${faculty.designation} - ${faculty.department}")
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Specialization: ${faculty.specialization ?: "N/A"}")
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Experience: ${faculty.experience ?: "N/A"}")
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Email: ${faculty.email ?: "N/A"}")
                }
            }

            // Action Buttons
            Column(
                Modifier
                    .gap(10.px)
            ) {
                Button(
                    attrs = Modifier
                        .padding(8.px, 16.px)
                        .fontSize(14.px)
                        .borderRadius(6.px)
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .toAttrs {
                            onClick { onEdit(faculty) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .padding(8.px, 16.px)
                        .fontSize(14.px)
                        .borderRadius(6.px)
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .toAttrs {
                            onClick { onDelete(faculty) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun FacultyForm(
    faculty: Faculty?,
    onSave: (Faculty) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(faculty?.name ?: "") }
    var designation by remember { mutableStateOf(faculty?.designation ?: "") }
    var department by remember { mutableStateOf(faculty?.department ?: "") }
    var specialization by remember { mutableStateOf(faculty?.specialization ?: "") }
    var experience by remember { mutableStateOf(faculty?.experience ?: "") }
    var email by remember { mutableStateOf(faculty?.email ?: "") }
    var phone by remember { mutableStateOf(faculty?.phone ?: "") }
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
            Text(if (faculty != null) "Edit Faculty" else "Add Faculty")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            // Name Field
            FormField("Name", name) { name = it }

            // Designation Field
            FormField("Designation", designation) { designation = it }

            // Department Field
            FormField("Department", department) { department = it }

            // Specialization Field
            FormField("Specialization", specialization) { specialization = it }

            // Experience Field
            FormField("Experience", experience) { experience = it }

            // Email Field
            FormField("Email", email, InputType.Email) { email = it }

            // Phone Field
            FormField("Phone", phone, InputType.Tel) { phone = it }

            // Action Buttons
            Row(
                Modifier
                    .fillMaxWidth()
                    .gap(10.px)
                    .margin(top = 20.px)
            ) {
                Button(
                    attrs = Modifier
                        .padding(12.px, 24.px)
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .borderRadius(8.px)
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .toAttrs {
                            onClick {
                                if (name.isNotEmpty() && designation.isNotEmpty() && department.isNotEmpty()) {
                                    onSave(
                                        Faculty(
                                            id = faculty?.id ?: "",
                                            name = name,
                                            designation = designation,
                                            department = department,
                                            specialization = specialization.takeIf { it.isNotEmpty() },
                                            experience = experience.takeIf { it.isNotEmpty() },
                                            email = email.takeIf { it.isNotEmpty() },
                                            phone = phone.takeIf { it.isNotEmpty() }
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
                        .padding(12.px, 24.px)
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .borderRadius(8.px)
                        .themeButton(colorMode, ButtonVariant.SECONDARY)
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

