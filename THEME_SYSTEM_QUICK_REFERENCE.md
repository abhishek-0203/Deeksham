# Admin Panel Theme System - Quick Reference

## 🎨 Using the Theme System

### Basic Pattern

```kotlin
@Composable
fun MyComponent() {
    val colorMode = ColorMode.current
    
    Column(
        Modifier
            .themeBackground(colorMode)  // Or themeSurface for cards
            .padding(20.px)
    ) {
        H2(attrs = Modifier.themeText(colorMode).toAttrs()) {
            Text("My Title")
        }
        
        P(attrs = Modifier.themeTextSecondary(colorMode).toAttrs()) {
            Text("Subtitle or description")
        }
    }
}
```

### Common Use Cases

#### 1. Creating a Card

```kotlin
Div(
    attrs = Modifier
        .fillMaxWidth()
        .themeCard(colorMode)  // Surface + Shadow + Padding combined
        .toAttrs()
) {
    Text("Card content")
}
```

#### 2. Styling Buttons

```kotlin
// Primary action button
Button(attrs = Modifier
    .themeButton(colorMode, ButtonVariant.PRIMARY)
    .toAttrs()
) { Text("Save") }

// Danger button
Button(attrs = Modifier
    .themeButton(colorMode, ButtonVariant.DANGER)
    .toAttrs()
) { Text("Delete") }

// Secondary button
Button(attrs = Modifier
    .themeButton(colorMode, ButtonVariant.SECONDARY)
    .toAttrs()
) { Text("Cancel") }

// Success button
Button(attrs = Modifier
    .themeButton(colorMode, ButtonVariant.SUCCESS)
    .toAttrs()
) { Text("Complete") }
```

#### 3. Form Inputs

```kotlin
Input(
    type = InputType.Text,
    attrs = Modifier
        .fillMaxWidth()
        .themeInput(colorMode)  // Includes background, color, border
        .toAttrs {
            value(text)
            onInput { text = it.value }
        }
)
```

#### 4. Form Labels

```kotlin
Label(
    attrs = Modifier
        .themeFormLabel(colorMode)  // Color + size + styling
        .toAttrs()
) {
    Text("Email")
}
```

#### 5. Badges/Tags

```kotlin
Span(
    attrs = Modifier
        .themeBadge(colorMode, BadgeVariant.SUCCESS)
        .toAttrs()
) {
    Text("Completed")
}
```

#### 6. Sidebar Items

```kotlin
Div(
    attrs = Modifier
        .themeSidebarItem(colorMode, isSelected = true)
        .toAttrs()
) {
    Text("Menu Item")
}
```

#### 7. Dividers

```kotlin
Div(attrs = Modifier
    .fillMaxWidth()
    .themeDivider(colorMode)
    .toAttrs()
)
```

#### 8. Headers with Shadows

```kotlin
Div(
    attrs = Modifier
        .fillMaxWidth()
        .themeSurface(colorMode)
        .themeShadow(colorMode)
        .padding(20.px)
        .toAttrs()
) {
    Text("Header with shadow")
}
```

## 🎯 Color Values

### Accessing Direct Colors

```kotlin
val colors = AdminTheme.getColors(colorMode)

// Use any color directly
.background(colors.primary)
.color(colors.text)
.border(1.px, LineStyle.Solid, colors.border)
```

### Available Color Properties

- `background` - Page background
- `surface` - Card surfaces
- `surfaceVariant` - Secondary surfaces
- `primary` - Primary color (blue)
- `primaryLight` - Light variant of primary
- `secondary` - Secondary color (purple)
- `success` - Success color (green)
- `warning` - Warning color (amber)
- `danger` - Danger color (red)
- `text` - Main text color
- `textSecondary` - Secondary text color
- `border` - Border color
- `borderLight` - Light border color
- `shadow` - Shadow color
- `shadowHover` - Hover shadow color
- `divider` - Divider color

## 📋 Complete Example

```kotlin
@Composable
fun MyManagementPage() {
    val colorMode = ColorMode.current
    var items by remember { mutableStateOf(listOf(...)) }
    
    Column(Modifier.fillMaxWidth()) {
        // Header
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
                Text("My Items")
            }
            
            Button(
                attrs = Modifier
                    .themeButton(colorMode, ButtonVariant.PRIMARY)
                    .toAttrs()
            ) {
                Text("+ Add Item")
            }
        }
        
        // Items List
        Column(Modifier.gap(16.px)) {
            items.forEach { item ->
                Div(
                    attrs = Modifier
                        .fillMaxWidth()
                        .themeCard(colorMode)
                        .toAttrs()
                ) {
                    H4(
                        attrs = Modifier
                            .fontSize(20.px)
                            .fontWeight(FontWeight.Bold)
                            .themeText(colorMode)
                            .toAttrs()
                    ) {
                        Text(item.title)
                    }
                    
                    P(
                        attrs = Modifier
                            .themeTextSecondary(colorMode)
                            .toAttrs()
                    ) {
                        Text(item.description)
                    }
                    
                    Row(Modifier.gap(10.px)) {
                        Button(
                            attrs = Modifier
                                .themeButton(colorMode, ButtonVariant.SECONDARY)
                                .toAttrs()
                        ) {
                            Text("Edit")
                        }
                        
                        Button(
                            attrs = Modifier
                                .themeButton(colorMode, ButtonVariant.DANGER)
                                .toAttrs()
                        ) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}
```

## 🎓 Best Practices

1. **Always pass colorMode**: Ensure `ColorMode.current` is available in your composable
2. **Use modifiers consistently**: Use the theme modifiers instead of manual colors
3. **Combine modifiers**: Stack multiple theme modifiers for complex styling
4. **Be consistent**: Use the same variant across similar components
5. **Test both modes**: Always test in both light and dark modes
6. **Reuse patterns**: Follow the same patterns for similar components

## ⚡ Quick Tips

- `themeCard()` = surface + shadow + padding (all in one!)
- `themeInput()` = background + color + border + padding (ready to use)
- `themeButton()` = all button styling (no need for extra modifiers)
- Use variant enum for semantic meaning (DANGER for destructive, SUCCESS for completion)
- Always use `AdminTheme.getColors()` if you need direct color access

## 📝 Checklist for New Components

- [ ] Import `AdminTheme`, `ButtonVariant`, `BadgeVariant`
- [ ] Get `val colorMode = ColorMode.current`
- [ ] Use `themeX()` modifiers for all styling
- [ ] Use appropriate button variants for actions
- [ ] Test in both light and dark modes
- [ ] Ensure text contrast meets accessibility standards
- [ ] Add proper shadows for depth

## 🚀 Ready to Use!

All utilities are compiled and ready. Start using them in your components today!

