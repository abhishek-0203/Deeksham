package edu.collage.deeksham.pages.admin

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.attributes.InputType
import edu.collage.deeksham.models.*

@Composable
fun PlacementsManagement() {
    var placementsList by remember {
        mutableStateOf(listOf(
            PlacementRecord(
                id = "1",
                studentName = "Arjun Kumar",
                course = "B.Tech CS",
                company = "Google",
                package_ = "45 LPA",
                year = "2024"
            ),
            PlacementRecord(
                id = "2",
                studentName = "Sneha Patel",
                course = "B.Tech IT",
                company = "Microsoft",
                package_ = "42 LPA",
                year = "2024"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingPlacement by remember { mutableStateOf<PlacementRecord?>(null) }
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
                Text("Placements Management")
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
                Text("+ Add Placement")
            }
        }

        if (!showAddForm && editingPlacement == null) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(16.px)
            ) {
                placementsList.forEach { placement ->
                    PlacementCard(
                        placement = placement,
                        onEdit = { editingPlacement = it },
                        onDelete = {
                            placementsList = placementsList.filter { p -> p.id != it.id }
                        }
                    )
                }
            }
        }

        if (showAddForm || editingPlacement != null) {
            PlacementForm(
                placement = editingPlacement,
                onSave = { placement ->
                    if (editingPlacement != null) {
                        placementsList = placementsList.map {
                            if (it.id == placement.id) placement else it
                        }
                        editingPlacement = null
                    } else {
                        placementsList = placementsList + placement.copy(id = (placementsList.size + 1).toString())
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingPlacement = null
                }
            )
        }
    }
}

@Composable
fun PlacementCard(
    placement: PlacementRecord,
    onEdit: (PlacementRecord) -> Unit,
    onDelete: (PlacementRecord) -> Unit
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
                    Text(placement.studentName)
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Course: ${placement.course}")
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Company: ${placement.company}")
                }

                P(
                    attrs = Modifier
                        .fontSize(16.px)
                        .fontWeight(FontWeight.Bold)
                        .color(rgb(16, 185, 129))
                        .toAttrs()
                ) {
                    Text("Package: ${placement.package_}")
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text("Year: ${placement.year}")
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
                            onClick { onEdit(placement) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onDelete(placement) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun PlacementForm(
    placement: PlacementRecord?,
    onSave: (PlacementRecord) -> Unit,
    onCancel: () -> Unit
) {
    var studentName by remember { mutableStateOf(placement?.studentName ?: "") }
    var course by remember { mutableStateOf(placement?.course ?: "") }
    var company by remember { mutableStateOf(placement?.company ?: "") }
    var packageValue by remember { mutableStateOf(placement?.package_ ?: "") }
    var year by remember { mutableStateOf(placement?.year ?: "") }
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
            Text(if (placement != null) "Edit Placement" else "Add Placement")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            FormField("Student Name", studentName) { studentName = it }
            FormField("Course", course) { course = it }
            FormField("Company", company) { company = it }
            FormField("Package", packageValue) { packageValue = it }
            FormField("Year", year) { year = it }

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
                                if (studentName.isNotEmpty() && course.isNotEmpty() &&
                                    company.isNotEmpty() && packageValue.isNotEmpty() && year.isNotEmpty()) {
                                    onSave(
                                        PlacementRecord(
                                            id = placement?.id ?: "",
                                            studentName = studentName,
                                            course = course,
                                            company = company,
                                            package_ = packageValue,
                                            year = year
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
fun NewsManagement() {
    var newsList by remember {
        mutableStateOf(listOf(
            NewsItem(
                id = "1",
                title = "New Computer Lab Inaugurated",
                content = "State-of-the-art computer lab with 100+ systems inaugurated today",
                date = "2024-03-10",
                category = "infrastructure"
            ),
            NewsItem(
                id = "2",
                title = "Students Win National Hackathon",
                content = "Our students secured first place in the National Hackathon Competition",
                date = "2024-03-12",
                category = "achievements"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingNews by remember { mutableStateOf<NewsItem?>(null) }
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
                Text("News Management")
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
                Text("+ Add News")
            }
        }

        if (!showAddForm && editingNews == null) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(16.px)
            ) {
                newsList.forEach { news ->
                    NewsCard(
                        news = news,
                        onEdit = { editingNews = it },
                        onDelete = {
                            newsList = newsList.filter { n -> n.id != it.id }
                        }
                    )
                }
            }
        }

        if (showAddForm || editingNews != null) {
            NewsForm(
                news = editingNews,
                onSave = { news ->
                    if (editingNews != null) {
                        newsList = newsList.map {
                            if (it.id == news.id) news else it
                        }
                        editingNews = null
                    } else {
                        newsList = newsList + news.copy(id = (newsList.size + 1).toString())
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingNews = null
                }
            )
        }
    }
}

@Composable
fun NewsCard(
    news: NewsItem,
    onEdit: (NewsItem) -> Unit,
    onDelete: (NewsItem) -> Unit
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
                    Text(news.title)
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .margin(bottom = 10.px)
                        .toAttrs()
                ) {
                    Text(news.content)
                }

                Row(
                    Modifier
                        .gap(15.px),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    P(
                        attrs = Modifier
                            .fontSize(14.px)
                            .themeTextSecondary(colorMode)
                            .toAttrs()
                    ) {
                        Text("📅 ${news.date}")
                    }

                    Span(
                        attrs = Modifier
                            .padding(4.px, 10.px)
                            .fontSize(12.px)
                            .borderRadius(20.px)
                            .background(rgba(59, 130, 246, 0.1))
                            .color(rgb(59, 130, 246))
                            .toAttrs()
                    ) {
                        Text(news.category)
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
                        .color(Colors.White)
                        .cursor(Cursor.Pointer)
                        .toAttrs {
                            onClick { onEdit(news) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onDelete(news) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun NewsForm(
    news: NewsItem?,
    onSave: (NewsItem) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf(news?.title ?: "") }
    var content by remember { mutableStateOf(news?.content ?: "") }
    var date by remember { mutableStateOf(news?.date ?: "") }
    var category by remember { mutableStateOf(news?.category ?: "general") }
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
            Text(if (news != null) "Edit News" else "Add News")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            FormField("Title", title) { title = it }
            FormTextArea("Content", content) { content = it }
            FormField("Date", date, InputType.Date) { date = it }
            FormSelect("Category", category, listOf("general", "academic", "infrastructure", "achievements", "announcements")) { category = it }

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
                                if (title.isNotEmpty() && content.isNotEmpty() && date.isNotEmpty()) {
                                    onSave(
                                        NewsItem(
                                            id = news?.id ?: "",
                                            title = title,
                                            content = content,
                                            date = date,
                                            category = category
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

