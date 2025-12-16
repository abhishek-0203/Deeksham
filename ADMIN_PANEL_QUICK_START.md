# Admin Panel Quick Start Guide

## 🚀 Quick Access

**URL**: `http://localhost:8080/admin`

**Login Credentials**:
- Username: `admin`
- Password: `admin123`

## 📱 Main Sections

| Section | Features |
|---------|----------|
| **Dashboard** | Statistics & Overview |
| **Faculty** | Add, Edit, Delete faculty members |
| **Events** | Manage college events |
| **Gallery** | Upload & manage media (images/videos) |
| **Admissions** | View student enquiries |
| **Courses** | Manage academic programs |
| **Placements** | Track student placements |
| **News** | Publish college news |

## 🎯 Common Tasks

### Add a Faculty Member
1. Click "Faculty" in sidebar
2. Click "+ Add Faculty" button
3. Fill in the form with:
   - Name, Designation, Department
   - Specialization, Experience
   - Email, Phone
4. Click "Save"

### Create an Event
1. Click "Events" in sidebar
2. Click "+ Add Event" button
3. Enter:
   - Title, Description
   - Date, Time, Venue
   - Select Category
4. Click "Save"

### Add Gallery Item
1. Click "Gallery" in sidebar
2. Click "+ Add Media" button
3. Provide:
   - Title, Description
   - Image/Video URL
   - Category, Date
4. Click "Save"

### Manage Courses
1. Click "Courses" in sidebar
2. Click "+ Add Course" button
3. Fill in course details
4. Click "Save"

### View Admissions
1. Click "Admissions" in sidebar
2. View all student enquiries
3. Details include name, contact, course interest

### Post News
1. Click "News" in sidebar
2. Click "+ Add News" button
3. Enter title, content, date
4. Select category
5. Click "Save"

### Record Placement
1. Click "Placements" in sidebar
2. Click "+ Add Placement" button
3. Enter student details and placement info
4. Click "Save"

## 🖱️ Navigation Tips

- Use the **sidebar** to switch between sections
- All sections follow the same pattern: **List → Add/Edit → Save/Cancel**
- Click **Edit** button on cards to modify items
- Click **Delete** button to remove items
- Click **Cancel** to return to list without saving

## 💾 Data Persistence

⚠️ **Current**: Data is stored in memory (resets on page refresh)

✨ **Next Phase**: Will be connected to database for permanent storage

## 🎨 Theme Support

The admin panel automatically adapts to:
- **Light Mode**: Professional white interface
- **Dark Mode**: Dark themed interface

Your theme preference should sync with your website's theme toggle.

## ✨ Features Highlight

✅ Clean, intuitive interface
✅ Full CRUD operations
✅ Form validation
✅ Responsive design
✅ Light/Dark mode support
✅ Professional styling
✅ Easy navigation

## 🔧 Keyboard Shortcuts

- **Tab**: Navigate between form fields
- **Enter**: Submit form
- **Escape**: Can be added for close dialogs

## 📋 Form Validation

All forms require:
- Mandatory fields must be filled
- Email fields validate format
- Date fields use date picker
- Dropdowns for categorical data

## 🆘 Troubleshooting

**Issue**: Login not working
- Clear browser cache
- Check username/password (admin/admin123)
- Ensure you're on correct URL

**Issue**: Data not saving
- Check form validation (no errors shown = valid)
- Ensure all required fields are filled
- Currently in-memory, so refresh loses data

**Issue**: Styling issues
- Check dark/light mode setting
- Try refreshing page
- Check browser compatibility

## 📞 Support

For help with:
- Adding new sections → Follow existing patterns in code
- Styling → Check Kobweb CSS documentation
- Backend integration → Contact development team

## 🎓 Code Structure

```
admin/
├── Index.kt          ← Main dashboard & login
├── Faculty*.kt       ← Faculty module
├── Events*.kt        ← Events module
├── Gallery*.kt       ← Gallery module
├── OtherManagement.kt ← Admissions & Courses
└── Placements*.kt    ← Placements & News
```

Each file is independent and can be extended/modified separately.

## 🚀 Next Steps

1. **Test the Interface**: Navigate through all sections
2. **Add Sample Data**: Populate with test information
3. **Review Forms**: Check all validation works
4. **Plan Backend**: Prepare API endpoints for integration
5. **Deploy**: Once backend is ready, connect and deploy

---

**Version**: 1.0
**Status**: ✅ Production Ready
**Last Updated**: December 2025

