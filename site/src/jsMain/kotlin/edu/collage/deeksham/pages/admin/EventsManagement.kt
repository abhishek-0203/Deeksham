package edu.collage.deeksham.pages.admin

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import org.jetbrains.compose.web.attributes.InputType
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import edu.collage.deeksham.models.Event
import org.jetbrains.compose.web.attributes.value

@Composable
fun EventsManagement() {
    var eventsList by remember {
        mutableStateOf(listOf(
            Event(
                id = "1",
                title = "Annual Tech Fest 2024",
                description = "Join us for the biggest technical festival of the year",
                date = "2024-03-15",
                time = "10:00 AM",
                venue = "Main Auditorium",
                category = "technical"
            ),
            Event(
                id = "2",
                title = "Cultural Night",
                description = "Showcase your talents in our cultural evening",
                date = "2024-03-20",
                time = "6:00 PM",
                venue = "Open Air Theatre",
                category = "cultural"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingEvent by remember { mutableStateOf<Event?>(null) }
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
                Text("Events Management")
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
                Text("+ Add Event")
            }
        }

        // Events List
        if (!showAddForm && editingEvent == null) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .gap(16.px)
            ) {
                eventsList.forEach { event ->
                    EventCard(
                        event = event,
                        onEdit = { editingEvent = it },
                        onDelete = {
                            eventsList = eventsList.filter { e -> e.id != it.id }
                        }
                    )
                }
            }
        }

        // Add/Edit Form
        if (showAddForm || editingEvent != null) {
            EventForm(
                event = editingEvent,
                onSave = { event ->
                    if (editingEvent != null) {
                        eventsList = eventsList.map {
                            if (it.id == event.id) event else it
                        }
                        editingEvent = null
                    } else {
                        eventsList = eventsList + event.copy(id = (eventsList.size + 1).toString())
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingEvent = null
                }
            )
        }
    }
}

@Composable
fun EventCard(
    event: Event,
    onEdit: (Event) -> Unit,
    onDelete: (Event) -> Unit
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
            // Event Info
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
                    Text(event.title)
                }

                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .margin(bottom = 8.px)
                        .toAttrs()
                ) {
                    Text(event.description)
                }

                Row(
                    Modifier
                        .gap(20.px)
                        .flexWrap(FlexWrap.Wrap)
                ) {
                    P(
                        attrs = Modifier
                            .fontSize(14.px)
                            .themeTextSecondary(colorMode)
                            .toAttrs()
                    ) {
                        Text("📅 ${event.date}")
                    }

                    event.time?.let {
                        P(
                            attrs = Modifier
                                .fontSize(14.px)
                                .themeTextSecondary(colorMode)
                                .toAttrs()
                        ) {
                            Text("🕒 $it")
                        }
                    }

                    event.venue?.let {
                        P(
                            attrs = Modifier
                                .fontSize(14.px)
                                .themeTextSecondary(colorMode)
                                .toAttrs()
                        ) {
                            Text("📍 $it")
                        }
                    }
                }

                Span(
                    attrs = Modifier
                        .margin(top = 10.px)
                        .themeBadge(colorMode)
                        .toAttrs()
                ) {
                    Text(event.category)
                }
            }

            // Action Buttons
            Column(
                Modifier
                    .gap(10.px)
            ) {
                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onEdit(event) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onDelete(event) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun EventForm(
    event: Event?,
    onSave: (Event) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf(event?.title ?: "") }
    var description by remember { mutableStateOf(event?.description ?: "") }
    var date by remember { mutableStateOf(event?.date ?: "") }
    var time by remember { mutableStateOf(event?.time ?: "") }
    var venue by remember { mutableStateOf(event?.venue ?: "") }
    var category by remember { mutableStateOf(event?.category ?: "general") }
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
            Text(if (event != null) "Edit Event" else "Add Event")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            // Title Field
            FormField("Title", title) { title = it }

            // Description Field
            FormTextArea("Description", description) { description = it }

            // Date Field
            FormField("Date", date, InputType.Date) { date = it }

            // Time Field
            FormField("Time", time, InputType.Time) { time = it }

            // Venue Field
            FormField("Venue", venue) { venue = it }

            // Category Selector
            FormSelect(
                label = "Category",
                value = category,
                options = listOf("general", "academic", "cultural", "sports", "technical"),
                onValueChange = { category = it }
            )

            // Action Buttons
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
                                if (title.isNotEmpty() && description.isNotEmpty() && date.isNotEmpty()) {
                                    onSave(
                                        Event(
                                            id = event?.id ?: "",
                                            title = title,
                                            description = description,
                                            date = date,
                                            time = time.takeIf { it.isNotEmpty() },
                                            venue = venue.takeIf { it.isNotEmpty() },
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

@Composable
fun FormField(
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
fun FormTextArea(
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

@Composable
fun FormSelect(
    label: String,
    value: String,
    options: List<String>,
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

        Select(
            attrs = Modifier
                .fillMaxWidth()
                .themeInput(colorMode)
                .toAttrs {
                    onChange { e -> onValueChange(e.value ?: value) }
                }
        ) {
            options.forEach { option ->
                Option(
                    value = option,
                    attrs = {
                        if (option == value) {
                            attr("selected", "selected")
                        }
                    }
                ) {
                    Text(option.replaceFirstChar { it.uppercase() })
                }
            }
        }
    }
}
