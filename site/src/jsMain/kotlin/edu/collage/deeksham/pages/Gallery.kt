package edu.collage.deeksham.pages

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import edu.collage.deeksham.components.layouts.PageLayoutData
import edu.collage.deeksham.theme.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Text

// Gallery image data class
data class GalleryImage(
    val src: String,
    val title: String,
    val category: GalleryCategory,
    val description: String = ""
)

enum class GalleryCategory(val displayName: String) {
    ALL("All"),
    CAMPUS("Campus"),
    EVENTS("Events"),
    ACADEMICS("Academics"),
    SPORTS("Sports"),
    CULTURAL("Cultural")
}

// Responsive gallery grid style
val GalleryGridStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Grid)
            .gap(1.5.cssRem)
            .gridTemplateColumns { repeat(1) { size(1.fr) } }
    }
    Breakpoint.SM {
        Modifier.gridTemplateColumns { repeat(2) { size(1.fr) } }
    }
    Breakpoint.MD {
        Modifier.gridTemplateColumns { repeat(3) { size(1.fr) } }
    }
    Breakpoint.LG {
        Modifier.gridTemplateColumns { repeat(4) { size(1.fr) } }
    }
}

// Category filter button style
val CategoryButtonStyle = CssStyle {
    base {
        Modifier
            .padding(topBottom = 0.6.cssRem, leftRight = 1.25.cssRem)
            .borderRadius(50.px)
            .fontSize(0.9.cssRem)
            .fontWeight(600)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("all", 200.ms))
    }
}

// Image card hover style
val ImageCardStyle = CssStyle {
    base {
        Modifier
            .borderRadius(16.px)
            .overflow(Overflow.Hidden)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("all", 300.ms))
            .boxShadow(0.px, 4.px, 20.px, 0.px, rgba(0, 0, 0, 0.1))
    }
}

@InitRoute
fun initGalleryPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("Gallery - Deeksham College"))
}

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun GalleryPage() {
    var selectedCategory by remember { mutableStateOf(GalleryCategory.ALL) }
    var selectedImage by remember { mutableStateOf<GalleryImage?>(null) }

    // Gallery images collection
    val galleryImages = remember {
        listOf(
            GalleryImage("https://images.unsplash.com/photo-1562774053-701939374585?w=800&q=80", "Campus View", GalleryCategory.CAMPUS, "Beautiful view of our main campus building"),
            GalleryImage("https://images.unsplash.com/photo-1521587760476-6c12a4b040da?w=800&q=80", "Library", GalleryCategory.ACADEMICS, "State-of-the-art library facilities"),
            GalleryImage("https://images.unsplash.com/photo-1574629810360-7efbbe195018?w=800&q=80", "Sports Ground", GalleryCategory.SPORTS, "Multi-purpose sports complex"),
            GalleryImage("https://images.unsplash.com/photo-1523580494863-6f3031224c94?w=800&q=80", "Annual Day", GalleryCategory.EVENTS, "Annual day celebrations"),
            GalleryImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=800&q=80", "Cultural Fest", GalleryCategory.CULTURAL, "Students performing at cultural fest"),
            GalleryImage("https://images.unsplash.com/photo-1580582932707-520aed937b7b?w=800&q=80", "Classroom", GalleryCategory.ACADEMICS, "Modern smart classrooms"),
            GalleryImage("https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=800&q=80", "Sports Day", GalleryCategory.SPORTS, "Annual sports day events"),
            GalleryImage("https://images.unsplash.com/photo-1505373877841-8d25f7d46678?w=800&q=80", "Seminar Hall", GalleryCategory.EVENTS, "Seminar and conference hall"),
            GalleryImage("https://images.unsplash.com/photo-1508700929628-666bc8bd84ea?w=800&q=80", "Dance Performance", GalleryCategory.CULTURAL, "Classical dance performance"),
            GalleryImage("https://images.unsplash.com/photo-1541339907198-e08756dedf3f?w=800&q=80", "Garden Area", GalleryCategory.CAMPUS, "Beautiful campus garden"),
            GalleryImage("https://images.unsplash.com/photo-1607237138185-eedd9c632b0b?w=800&q=80", "College Building", GalleryCategory.CAMPUS, "Main administrative building"),
            GalleryImage("https://images.unsplash.com/photo-1427504494785-3a9ca7044f45?w=800&q=80", "Graduation Day", GalleryCategory.EVENTS, "Convocation ceremony"),
            GalleryImage("https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=800&q=80", "Lecture Hall", GalleryCategory.ACADEMICS, "Interactive learning sessions"),
            GalleryImage("https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?w=800&q=80", "Gym & Fitness", GalleryCategory.SPORTS, "State-of-the-art fitness center"),
            GalleryImage("https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=800&q=80", "Music Event", GalleryCategory.CULTURAL, "Annual music festival"),
            GalleryImage("https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=800&q=80", "Study Area", GalleryCategory.ACADEMICS, "Quiet study spaces for students")
        )
    }

    val filteredImages = remember(selectedCategory) {
        if (selectedCategory == GalleryCategory.ALL) galleryImages
        else galleryImages.filter { it.category == selectedCategory }
    }

    Box(
        Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(topBottom = 3.cssRem, leftRight = 2.cssRem)
                .maxWidth(1400.px),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Section
            GalleryHeader()

            // Category Filter
            CategoryFilter(
                categories = GalleryCategory.entries,
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )

            // Gallery Grid
            GalleryGrid(
                images = filteredImages,
                onImageClick = { selectedImage = it }
            )
        }

        // Lightbox Modal
        selectedImage?.let { image ->
            val currentIndex = filteredImages.indexOf(image)
            val hasPrevious = currentIndex > 0
            val hasNext = currentIndex < filteredImages.size - 1

            LightboxModal(
                image = image,
                onClose = { selectedImage = null },
                onPrevious = {
                    if (hasPrevious) {
                        selectedImage = filteredImages[currentIndex - 1]
                    }
                },
                onNext = {
                    if (hasNext) {
                        selectedImage = filteredImages[currentIndex + 1]
                    }
                },
                hasPrevious = hasPrevious,
                hasNext = hasNext
            )
        }
    }
}

@Composable
private fun GalleryHeader() {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 3.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Badge
        Div(
            Modifier
                .padding(topBottom = 0.5.cssRem, leftRight = 1.cssRem)
                .borderRadius(50.px)
                .backgroundColor(rgba(59, 130, 246, 0.1))
                .margin(bottom = 1.cssRem)
                .toAttrs()
        ) {
            SpanText(
                "📸 Campus Gallery",
                Modifier
                    .fontSize(0.875.cssRem)
                    .fontWeight(600)
                    .color(ColorTheme.primaryBlue)
            )
        }

        SpanText(
            "Capturing Moments at Deeksham",
            Modifier
                .fontSize(2.75.cssRem)
                .fontWeight(800)
                .color(ColorMode.current.textPrimary())
                .textAlign(TextAlign.Center)
        )

        SpanText(
            "Explore our vibrant campus life through these memorable snapshots of events, activities, and everyday moments",
            Modifier
                .fontSize(1.125.cssRem)
                .color(ColorMode.current.textSecondary())
                .textAlign(TextAlign.Center)
                .maxWidth(700.px)
                .margin(top = 1.cssRem)
                .lineHeight(1.6)
        )
    }
}

@Composable
private fun CategoryFilter(
    categories: List<GalleryCategory>,
    selectedCategory: GalleryCategory,
    onCategorySelected: (GalleryCategory) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 2.cssRem)
            .gap(0.75.cssRem)
            .flexWrap(FlexWrap.Wrap),
        verticalAlignment = Alignment.CenterVertically
    ) {
        categories.forEach { category ->
            val isSelected = category == selectedCategory
            Div(
                CategoryButtonStyle.toModifier()
                    .backgroundColor(
                        if (isSelected) ColorTheme.primaryBlue
                        else ColorMode.current.surfaceElevated()
                    )
                    .color(
                        if (isSelected) rgba(255, 255, 255, 1.0)
                        else ColorMode.current.textSecondary()
                    )
                    .border(
                        1.px,
                        LineStyle.Solid,
                        if (isSelected) ColorTheme.primaryBlue else ColorMode.current.border()
                    )
                    .onClick { onCategorySelected(category) }
                    .toAttrs()
            ) {
                Text(category.displayName)
            }
        }
    }
}

@Composable
private fun GalleryGrid(
    images: List<GalleryImage>,
    onImageClick: (GalleryImage) -> Unit
) {
    if (images.isEmpty()) {
        Box(
            Modifier
                .fillMaxWidth()
                .padding(4.cssRem),
            contentAlignment = Alignment.Center
        ) {
            SpanText(
                "No images found in this category",
                Modifier.color(ColorMode.current.textMuted())
            )
        }
    } else {
        Div(GalleryGridStyle.toModifier().toAttrs()) {
            images.forEach { image ->
                GalleryImageCard(image, onImageClick)
            }
        }
    }
}

@Composable
private fun GalleryImageCard(
    image: GalleryImage,
    onClick: (GalleryImage) -> Unit
) {
    var isHovered by remember { mutableStateOf(false) }

    Div(
        ImageCardStyle.toModifier()
            .backgroundColor(ColorMode.current.surface())
            .border(1.px, LineStyle.Solid, ColorMode.current.border())
            .transform { if (isHovered) translateY((-5).px) else translateY(0.px) }
            .boxShadow(
                offsetX = 0.px,
                offsetY = if (isHovered) 12.px else 4.px,
                blurRadius = if (isHovered) 30.px else 20.px,
                color = rgba(0, 0, 0, if (isHovered) 0.15 else 0.1)
            )
            .onMouseEnter { isHovered = true }
            .onMouseLeave { isHovered = false }
            .onClick { onClick(image) }
            .toAttrs()
    ) {
        // Image Container
        Box(
            Modifier
                .fillMaxWidth()
                .height(220.px)
                .overflow(Overflow.Hidden)
        ) {
            Img(
                src = image.src,
                alt = image.title,
                attrs = Modifier
                    .fillMaxSize()
                    .objectFit(ObjectFit.Cover)
                    .transition(Transition.of("transform", 300.ms))
                    .transform { if (isHovered) scale(1.05) else scale(1.0) }
                    .toAttrs()
            )

            // Overlay on hover
            if (isHovered) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .backgroundColor(rgba(0, 0, 0, 0.3))
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                ) {
                    // View icon
                    Div(
                        Modifier
                            .width(50.px)
                            .height(50.px)
                            .borderRadius(50.percent)
                            .backgroundColor(rgba(255, 255, 255, 0.9))
                            .display(DisplayStyle.Flex)
                            .alignItems(AlignItems.Center)
                            .justifyContent(JustifyContent.Center)
                            .toAttrs()
                    ) {
                        SpanText("🔍", Modifier.fontSize(1.5.cssRem))
                    }
                }
            }
        }

        // Image Info
        Column(
            Modifier
                .fillMaxWidth()
                .padding(1.cssRem)
                .gap(0.5.cssRem)
        ) {
            SpanText(
                image.title,
                Modifier
                    .fontSize(1.cssRem)
                    .fontWeight(700)
                    .color(ColorMode.current.textPrimary())
            )

            Row(
                Modifier.gap(0.5.cssRem),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Category badge
                Div(
                    Modifier
                        .padding(topBottom = 0.25.cssRem, leftRight = 0.75.cssRem)
                        .borderRadius(50.px)
                        .backgroundColor(getCategoryColor(image.category))
                        .toAttrs()
                ) {
                    SpanText(
                        image.category.displayName,
                        Modifier
                            .fontSize(0.75.cssRem)
                            .fontWeight(600)
                            .color(rgba(255, 255, 255, 1.0))
                    )
                }
            }
        }
    }
}

@Composable
private fun LightboxModal(
    image: GalleryImage,
    onClose: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    hasPrevious: Boolean,
    hasNext: Boolean
) {
    // Backdrop
    Div(
        Modifier
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .right(0.px)
            .bottom(0.px)
            .backgroundColor(rgba(0, 0, 0, 0.9))
            .zIndex(1000)
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .justifyContent(JustifyContent.Center)
            .toAttrs()
    ) {
        // Backdrop click handler (separate div for backdrop clicks only)
        Div(
            Modifier
                .position(Position.Absolute)
                .top(0.px)
                .left(0.px)
                .right(0.px)
                .bottom(0.px)
                .cursor(Cursor.Pointer)
                .onClick { onClose() }
                .toAttrs()
        ) {}

        // Close button
        Div(
            Modifier
                .position(Position.Absolute)
                .top(20.px)
                .right(20.px)
                .width(50.px)
                .height(50.px)
                .borderRadius(50.percent)
                .backgroundColor(rgba(255, 255, 255, 0.2))
                .display(DisplayStyle.Flex)
                .alignItems(AlignItems.Center)
                .justifyContent(JustifyContent.Center)
                .cursor(Cursor.Pointer)
                .zIndex(1010)
                .transition(Transition.of("background-color", 200.ms))
                .onClick { onClose() }
                .toAttrs()
        ) {
            SpanText("✕", Modifier.fontSize(1.5.cssRem).color(rgba(255, 255, 255, 1.0)))
        }

        // Previous button
        Div(
            Modifier
                .position(Position.Absolute)
                .left(20.px)
                .top(50.percent)
                .transform { translateY((-50).percent) }
                .width(60.px)
                .height(60.px)
                .borderRadius(50.percent)
                .backgroundColor(if (hasPrevious) rgba(255, 255, 255, 0.2) else rgba(255, 255, 255, 0.05))
                .display(DisplayStyle.Flex)
                .alignItems(AlignItems.Center)
                .justifyContent(JustifyContent.Center)
                .cursor(if (hasPrevious) Cursor.Pointer else Cursor.NotAllowed)
                .zIndex(1010)
                .transition(Transition.of("all", 200.ms))
                .opacity(if (hasPrevious) 1.0 else 0.3)
                .onClick { if (hasPrevious) onPrevious() }
                .toAttrs()
        ) {
            SpanText(
                "◀",
                Modifier
                    .fontSize(1.5.cssRem)
                    .color(rgba(255, 255, 255, if (hasPrevious) 1.0 else 0.5))
            )
        }

        // Next button
        Div(
            Modifier
                .position(Position.Absolute)
                .right(20.px)
                .top(50.percent)
                .transform { translateY((-50).percent) }
                .width(60.px)
                .height(60.px)
                .borderRadius(50.percent)
                .backgroundColor(if (hasNext) rgba(255, 255, 255, 0.2) else rgba(255, 255, 255, 0.05))
                .display(DisplayStyle.Flex)
                .alignItems(AlignItems.Center)
                .justifyContent(JustifyContent.Center)
                .cursor(if (hasNext) Cursor.Pointer else Cursor.NotAllowed)
                .zIndex(1010)
                .transition(Transition.of("all", 200.ms))
                .opacity(if (hasNext) 1.0 else 0.3)
                .onClick { if (hasNext) onNext() }
                .toAttrs()
        ) {
            SpanText(
                "▶",
                Modifier
                    .fontSize(1.5.cssRem)
                    .color(rgba(255, 255, 255, if (hasNext) 1.0 else 0.5))
            )
        }

        // Image content container
        Div(
            Modifier
                .maxWidth(85.percent)
                .maxHeight(85.percent)
                .display(DisplayStyle.Flex)
                .flexDirection(FlexDirection.Column)
                .alignItems(AlignItems.Center)
                .zIndex(1005)
                .toAttrs()
        ) {
            Img(
                src = image.src,
                alt = image.title,
                attrs = Modifier
                    .maxWidth(100.percent)
                    .maxHeight(75.vh)
                    .objectFit(ObjectFit.Contain)
                    .borderRadius(12.px)
                    .boxShadow(0.px, 10.px, 40.px, 0.px, rgba(0, 0, 0, 0.5))
                    .toAttrs()
            )

            // Image info
            Column(
                Modifier
                    .padding(top = 1.5.cssRem)
                    .gap(0.5.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SpanText(
                    image.title,
                    Modifier
                        .fontSize(1.5.cssRem)
                        .fontWeight(700)
                        .color(rgba(255, 255, 255, 1.0))
                )
                if (image.description.isNotEmpty()) {
                    SpanText(
                        image.description,
                        Modifier
                            .fontSize(1.cssRem)
                            .color(rgba(255, 255, 255, 0.7))
                            .textAlign(TextAlign.Center)
                    )
                }

                // Image counter indicator
                SpanText(
                    image.category.displayName,
                    Modifier
                        .fontSize(0.875.cssRem)
                        .color(rgba(255, 255, 255, 0.5))
                        .margin(top = 0.5.cssRem)
                )
            }
        }
    }
}

private fun getCategoryColor(category: GalleryCategory): CSSColorValue {
    return when (category) {
        GalleryCategory.ALL -> ColorTheme.primaryBlue
        GalleryCategory.CAMPUS -> ColorTheme.accentGreen
        GalleryCategory.EVENTS -> ColorTheme.accentOrange
        GalleryCategory.ACADEMICS -> ColorTheme.primaryDeep
        GalleryCategory.SPORTS -> ColorTheme.accentPurple
        GalleryCategory.CULTURAL -> ColorTheme.accentYellow
    }
}
