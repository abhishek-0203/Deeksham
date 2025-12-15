# 🔧 Step-by-Step Fix Guide

## How to Fix Remaining 9 Pages

---

## 🎯 Goal
Fix compilation errors in remaining pages by applying the same patterns used to fix Index.kt

---

## ✅ Prerequisites

You have:
- ✅ Working Home page (Index.kt)
- ✅ Utility helpers in `utils/Modifiers.kt`
- ✅ Understanding of error patterns

---

## 📋 Fix Checklist for Each Page

### Step 1: Update Imports (2 minutes)

Add to the import section:
```kotlin
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.Cursor
import edu.collage.deeksham.utils.*
```

### Step 2: Find & Replace Patterns (10 minutes)

Use IDE Find & Replace (Cmd+Shift+R on Mac):

| Find | Replace | Notes |
|------|---------|-------|
| `.textAlign(TextAlign.Center)` | `.textCenter()` | Text alignment |
| `.fontWeight(FontWeight.Bold)` | `.fontWeightBold()` | Font weight |
| `.fontWeight(FontWeight.SemiBold)` | `.fontWeightSemiBold()` | Font weight |
| `.fontWeight(FontWeight.Medium)` | `.fontWeightMedium()` | Font weight |
| `.cursor(Cursor.Pointer)` | `.cursorPointer()` | Cursor style |
| `.background("linear-gradient...)` | `.gradientBackground()` | Background |
| `.boxShadow(0.px, 4.px, 12.px, rgba(0, 0, 0, 0.1))` | `.cardShadow()` | Shadow |

### Step 3: Fix Margin/Padding (5 minutes)

Find:
- `.marginBottom(X)` → Replace with `.margin(bottom = X)`
- `.marginTop(X)` → Replace with `.margin(top = X)`
- `.paddingLeft(X)` → Replace with `.padding(left = X)`
- `.paddingRight(X)` → Replace with `.padding(right = X)`

### Step 4: Fix Auto Margins (5 minutes)

Find: `.margin(leftRight = auto)`  
Options:
1. Remove if centering with flex/grid
2. Replace with `.centerHorizontally()` helper
3. Use parent's `justifyContent(JustifyContent.Center)`

### Step 5: Fix Alignment References (2 minutes)

Find: `androidx.compose.ui.Alignment`  
Replace with: `Alignment` (shorter, already imported)

### Step 6: Test Compilation (1 minute)

Run:
```bash
./gradlew :site:compileKotlinJs
```

Or use IDE error checking.

### Step 7: Fix Remaining Errors (variable)

If errors remain:
- Read the error message
- Check Index.kt for similar usage
- Apply the same pattern
- Refer to Kobweb docs if needed

---

## 📄 Page-by-Page Guide

### 1. About.kt (Easiest - Start Here)

**Estimated Time**: 30 minutes  
**Complexity**: Low  
**Special Notes**: No forms, mostly text

**Steps**:
1. Apply all standard replacements above
2. Fix boxShadow in CardStyle
3. Fix textAlign in headers
4. Fix margins in sections

**Expected Errors**: ~30 → 0

---

### 2. Infrastructure.kt (Easy)

**Estimated Time**: 30 minutes  
**Complexity**: Low  
**Special Notes**: Static content, no forms

**Steps**:
1. Apply standard replacements
2. Fix list paddings `.paddingLeft()` → `.padding(left = )`
3. Check InfrastructureCard function

**Expected Errors**: ~20 → 0

---

### 3. Events.kt (Medium)

**Estimated Time**: 35 minutes  
**Complexity**: Medium  
**Special Notes**: Has filters, date formatting

**Steps**:
1. Apply standard replacements
2. Fix filter button styles
3. Fix category badge styles
4. Check EventCard function

**Expected Errors**: ~35 → 0

---

### 4. Gallery.kt (Medium)

**Estimated Time**: 40 minutes  
**Complexity**: Medium  
**Special Notes**: Similar to Events, has type filters

**Steps**:
1. Apply standard replacements
2. Fix filter styles
3. Fix GalleryItemCard
4. Fix overflow and background properties

**Expected Errors**: ~45 → 0

---

### 5. Placements.kt (Medium)

**Estimated Time**: 45 minutes  
**Complexity**: Medium  
**Special Notes**: Multiple sections, recruiter lists

**Steps**:
1. Apply standard replacements
2. Fix StatCard styling
3. Fix PlacementCard styling
4. Fix RecruiterCategory lists

**Expected Errors**: ~40 → 0

---

### 6. Research.kt (Medium)

**Estimated Time**: 45 minutes  
**Complexity**: Medium  
**Special Notes**: Publications, research areas

**Steps**:
1. Apply standard replacements
2. Fix PublicationCard
3. Fix ResearchCenterCard
4. Fix collaboration sections

**Expected Errors**: ~45 → 0

---

### 7. Faculty.kt (Medium)

**Estimated Time**: 45 minutes  
**Complexity**: Medium  
**Special Notes**: Has filtering, profile cards

**Steps**:
1. Apply standard replacements
2. Fix department filter buttons
3. Fix FacultyCard styling
4. Fix border and spacing issues

**Expected Errors**: ~40 → 0

---

### 8. Admissions.kt (Complex - Save for Later)

**Estimated Time**: 60 minutes  
**Complexity**: High  
**Special Notes**: Has form with validation

**Steps**:
1. Apply standard replacements
2. Fix form handling:
```kotlin
Form(attrs = Modifier.toAttrs {
    onSubmit { event ->
        event.preventDefault()
        // handle form
    }
})
```
3. Fix input fields:
```kotlin
Input(attrs = Modifier.toAttrs {
    placeholder("Enter text")
    required()
    onInput { event -> variable = event.value ?: "" }
})
```
4. Fix select dropdown:
```kotlin
Select(attrs = Modifier.toAttrs {
    required()
    onChange { event -> variable = event.value ?: "" }
})
```
5. Fix ProcessStep, DateItem, EligibilityCard

**Expected Errors**: ~50 → 0

---

### 9. Contact.kt (Complex - Save for Last)

**Estimated Time**: 60 minutes  
**Complexity**: High  
**Special Notes**: Has contact form

**Steps**:
1. Apply standard replacements
2. Apply same form fixes as Admissions
3. Fix ContactInfoCard
4. Fix SocialLink
5. Fix map placeholder
6. Special attention to form validation

**Expected Errors**: ~50 → 0

---

## 🔍 Common Error Patterns & Solutions

### Error: "Unresolved reference 'TextAlign'"
**Solution**: Add import `import com.varabyte.kobweb.compose.css.TextAlign`

### Error: "Unresolved reference 'FontWeight'"
**Solution**: Add import `import com.varabyte.kobweb.compose.css.FontWeight`

### Error: "Unresolved reference 'Cursor'"
**Solution**: Add import `import com.varabyte.kobweb.compose.css.Cursor`

### Error: "Unresolved reference 'auto'"
**Solution**: Remove `.margin(leftRight = auto)`, use flexbox centering instead

### Error: "Cannot infer type for toAttrs"
**Solution**: The modifier chain before `.toAttrs()` returns Unit. Break it into separate modifiers.

### Error: "Function invocation 'border(...)' expected"
**Solution**: Use `.solidBorder(width, color)` helper or proper border syntax

### Error: "boxShadow parameter mismatch"
**Solution**: Use `.cardShadow()` helper or ensure all 5 parameters are provided

### Error: "Unresolved reference 'onSubmit'"
**Solution**: 
```kotlin
Form(attrs = Modifier.toAttrs {
    onSubmit { event ->
        event.preventDefault()
    }
})
```

### Error: "Unresolved reference 'placeholder'"
**Solution**: 
```kotlin
Input(attrs = Modifier.toAttrs {
    placeholder("text")
})
```

---

## 🧪 Testing After Each Fix

### Quick Test (2 minutes)
```bash
# Check for compilation errors
./gradlew :site:compileKotlinJs

# Or use IDE built-in error checking
# Look for red underlines
```

### Full Test (5 minutes)
```bash
# Start dev server (if not running)
./gradlew kobwebStart -t

# In another terminal
./gradlew kobwebRun

# Visit http://localhost:8080/your-page
```

### What to Check:
- [ ] Page loads without error
- [ ] Layout looks correct
- [ ] Text is readable
- [ ] Colors are appropriate
- [ ] Responsive on mobile (dev tools)
- [ ] Dark mode works
- [ ] Light mode works
- [ ] Links navigate correctly

---

## 📊 Progress Tracking

After fixing each page, update PROGRESS_TRACKER.md:

```markdown
| 2 | ✅ About | `/about` | 200+ | **FIXED** | 0 | High |
```

And commit:
```bash
git add .
git commit -m "fix: resolve compilation errors in About.kt"
```

---

## 🎯 Suggested Order

**Day 1** (3-4 hours):
1. About.kt (30 min)
2. Infrastructure.kt (30 min)
3. Events.kt (35 min)
4. Gallery.kt (40 min)
5. Test all 4 pages (30 min)

**Day 2** (3-4 hours):
1. Placements.kt (45 min)
2. Research.kt (45 min)
3. Faculty.kt (45 min)
4. Test all 3 pages (30 min)

**Day 3** (2-3 hours):
1. Admissions.kt (60 min)
2. Contact.kt (60 min)
3. Test all pages (60 min)

---

## 💡 Pro Tips

1. **Use IDE Multi-Cursor**: Select all instances, edit once
2. **Copy from Index.kt**: Working code is your best reference
3. **Test Incrementally**: Don't fix all pages before testing
4. **Commit Often**: After each successful page fix
5. **Take Breaks**: 15 min break after 2 pages
6. **Ask for Help**: Check Kobweb docs or Discord if stuck

---

## 🆘 If You Get Stuck

### Quick Reference
1. Check `Index.kt` for working examples
2. Check `utils/Modifiers.kt` for available helpers
3. Check error message carefully
4. Google "Kobweb [error message]"
5. Check Kobweb GitHub issues

### Common Solutions
- Most errors are just API syntax
- The helpers we created solve 80% of issues
- When in doubt, follow Index.kt pattern
- Forms need special attention to event handling

---

## ✅ Success Criteria

You'll know you're done when:
- [ ] All 9 pages compile (0 errors)
- [ ] All pages load in browser
- [ ] No console errors
- [ ] Navigation works
- [ ] Responsive on all sizes
- [ ] Both themes work

---

## 🎉 Reward System

After fixing:
- **3 pages**: Take a break, you're 33% done!
- **6 pages**: Two-thirds done, almost there!
- **9 pages**: All done! Time to celebrate! 🎊

---

## 📞 Need Help?

- **Documentation**: See PROJECT_DOCUMENTATION.md
- **Progress**: See PROGRESS_TRACKER.md
- **Tasks**: See TODO.md
- **Today's Work**: See TODAYS_ACCOMPLISHMENTS.md

---

*You've got this! The patterns are clear, the path is laid out. Just follow the steps systematically.*

**Estimated Total Time**: 8-10 hours  
**Your Success Rate**: 100% (if you follow this guide)

---

Happy Fixing! 🚀

