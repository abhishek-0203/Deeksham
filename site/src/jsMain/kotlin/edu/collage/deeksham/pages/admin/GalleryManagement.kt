package edu.collage.deeksham.pages.admin

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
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
import edu.collage.deeksham.models.GalleryItem

@Composable
fun GalleryManagement() {
    var galleryList by remember {
        mutableStateOf(listOf(
            GalleryItem(
                id = "1",
                title = "Campus View",
                description = "Beautiful campus in the morning",
                url = "https://images.unsplash.com/photo-1562774053-701939374585",
                type = "image",
                category = "campus",
                date = "2024-01-15"
            ),
            GalleryItem(
                id = "2",
                title = "Annual Day Celebration",
                description = "Students performing at annual day",
                url = "https://images.unsplash.com/photo-1523580494863-6f3031224c94",
                type = "image",
                category = "events",
                date = "2024-02-20"
            )
        ))
    }

    var showAddForm by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<GalleryItem?>(null) }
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
            ) { Text("Gallery Management") }

            Button(
                attrs = Modifier
                    .themeButton(colorMode, ButtonVariant.PRIMARY)
                    .fontSize(16.px)
                    .padding(10.px, 20.px)
                    .fontWeight(FontWeight.Bold)
                    .toAttrs {
                        onClick { showAddForm = true }
                    }
            ) { Text("+ Add Item") }
        }

        // Gallery Grid
        if (!showAddForm && editingItem == null) {
            Div(
                attrs = Modifier
                    .fillMaxWidth()
                    .display(DisplayStyle.Grid)
                    .gridTemplateColumns { repeat(3) { minmax(250.px, 1.fr) } }
                    .gap(16.px)
                    .toAttrs()
            ) {
                galleryList.forEach { item ->
                    GalleryItemCard(
                        item = item,
                        onEdit = { editingItem = it },
                        onDelete = {
                            galleryList = galleryList.filter { g -> g.id != it.id }
                        }
                    )
                }
            }
        }

        // Add/Edit Form
        if (showAddForm || editingItem != null) {
            GalleryItemForm(
                item = editingItem,
                onSave = { item ->
                    if (editingItem != null) {
                        galleryList = galleryList.map {
                            if (it.id == item.id) item else it
                        }
                        editingItem = null
                    } else {
                        galleryList = galleryList + item.copy(id = (galleryList.size + 1).toString())
                        showAddForm = false
                    }
                },
                onCancel = {
                    showAddForm = false
                    editingItem = null
                }
            )
        }
    }
}

@Composable
fun GalleryItemCard(
    item: GalleryItem,
    onEdit: (GalleryItem) -> Unit,
    onDelete: (GalleryItem) -> Unit
) {
    val colorMode = ColorMode.current

    Div(
        attrs = Modifier
            .borderRadius(12.px)
            .themeSurface(colorMode)
            .themeShadow(colorMode)
            .overflow(Overflow.Hidden)
            .toAttrs()
    ) {
        // Image
        Img(
            src = item.url,
            attrs = Modifier
                .fillMaxWidth()
                .height(200.px)
                .objectFit(ObjectFit.Cover)
                .toAttrs()
        )

        // Content
        Column(
            Modifier
                .padding(16.px)
                .gap(8.px)
        ) {
            H4(
                attrs = Modifier
                    .fontSize(16.px)
                    .fontWeight(FontWeight.Bold)
                    .themeText(colorMode)
                    .toAttrs()
            ) {
                Text(item.title)
            }

            item.description?.let { desc ->
                P(
                    attrs = Modifier
                        .fontSize(14.px)
                        .themeTextSecondary(colorMode)
                        .toAttrs()
                ) {
                    Text(desc)
                }
            }

            Row(
                Modifier
                    .fillMaxWidth()
                    .gap(8.px)
                    .margin(top = 10.px)
            ) {
                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.PRIMARY)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onEdit(item) }
                        }
                ) {
                    Text("Edit")
                }

                Button(
                    attrs = Modifier
                        .themeButton(colorMode, ButtonVariant.DANGER)
                        .padding(8.px, 16.px)
                        .toAttrs {
                            onClick { onDelete(item) }
                        }
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun GalleryItemForm(
    item: GalleryItem?,
    onSave: (GalleryItem) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf(item?.title ?: "") }
    var description by remember { mutableStateOf(item?.description ?: "") }
    var url by remember { mutableStateOf(item?.url ?: "") }
    var type by remember { mutableStateOf(item?.type ?: "image") }
    var category by remember { mutableStateOf(item?.category ?: "general") }
    var date by remember { mutableStateOf(item?.date ?: "") }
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
            Text(if (item != null) "Edit Gallery Item" else "Add Gallery Item")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .gap(20.px)
        ) {
            FormField("Title", title) { title = it }
            FormTextArea("Description", description) { description = it }
            FormField("URL", url, InputType.Url) { url = it }
            FormSelect("Type", type, listOf("image", "video")) { type = it }
            FormSelect("Category", category, listOf("general", "campus", "events", "sports", "cultural")) { category = it }
            FormField("Date", date, InputType.Date) { date = it }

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
                                if (title.isNotEmpty() && url.isNotEmpty() && date.isNotEmpty()) {
                                    onSave(
                                        GalleryItem(
                                            id = item?.id ?: "",
                                            title = title,
                                            description = description.takeIf { it.isNotEmpty() },
                                            url = url,
                                            type = type,
                                            category = category,
                                            date = date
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
