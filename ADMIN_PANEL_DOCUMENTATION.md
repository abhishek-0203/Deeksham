# Admin Panel Documentation

## Overview
The Admin Panel for Deeksham College Website is now fully implemented with the following features:

## Access
- **URL**: `/admin`
- **Default Credentials** (for demo):
  - Username: `admin`
  - Password: `admin123`

## Features

### 1. Dashboard
- Overview statistics with cards showing:
  - Total Faculty count
  - Active Events count
  - Gallery Items count
  - Admissions count
- Recent activity section

### 2. Faculty Management
- View all faculty members
- Add new faculty with details:
  - Name, Designation, Department
  - Qualifications, Specialization
  - Experience, Email, Phone
- Edit existing faculty information
- Delete faculty records

### 3. Events Management
- View all events
- Add new events with:
  - Title, Description
  - Date, Time, Venue
  - Category (academic, cultural, sports, technical)
- Edit event details
- Delete events

### 4. Gallery Management
- Grid view of all media items
- Add new media (images/videos) with:
  - Title, Description
  - URL, Type (image/video)
  - Category, Date
- Edit media items
- Delete media

### 5. Admissions Management
- View admission enquiries submitted through the website
- Display student information:
  - Name, Email, Phone
  - Course of interest
  - Message/Query
  - Timestamp

### 6. Courses Management
- View all courses
- Add new courses with:
  - Slug, Title, Summary
  - Description, Duration
  - Eligibility criteria
- Edit course information
- Delete courses

### 7. Placements Management
- View placement records
- Add new placement records:
  - Student Name, Course
  - Company Name
  - Package offered
  - Year
- Edit placement records
- Delete records

### 8. News Management
- View all news items
- Add new news with:
  - Title, Content
  - Date, Category
- Edit news items
- Delete news

## Technical Implementation

### File Structure
```
site/src/jsMain/kotlin/edu/collage/deeksham/pages/admin/
├── Index.kt                        # Main dashboard and login
├── FacultyManagement.kt            # Faculty CRUD operations
├── EventsManagement.kt             # Events CRUD operations
├── GalleryManagement.kt            # Gallery CRUD operations
├── OtherManagement.kt              # Admissions & Courses management
└── PlacementsNewsManagement.kt     # Placements & News management
```

### Key Components

#### AdminDashboard
- Main entry point with authentication check
- Renders login page if not authenticated
- Shows dashboard content when authenticated

#### AdminLogin
- Clean login form with username and password
- Simple validation (demo purpose)
- Error messaging

#### AdminDashboardContent
- Left sidebar navigation
- Dynamic content area based on selected tab
- Responsive layout

#### Management Components
- Each section has:
  - List view with cards
  - Add/Edit forms
  - Delete functionality
  - Data persistence in component state (localStorage can be added)

### Reusable Form Components
- `FormField`: Text/Email/Tel input fields
- `FormTextArea`: Multi-line text input
- `FormSelect`: Dropdown selection

### Styling
- Modern, clean interface
- Light/Dark mode support
- Responsive design
- Professional color scheme (blue primary)
- Card-based layouts
- Smooth interactions

## Future Enhancements

1. **Backend Integration**
   - Connect to REST API or GraphQL
   - Real authentication (JWT/OAuth)
   - Data persistence in database

2. **Additional Features**
   - File upload for images
   - Rich text editor for content
   - Search and filter functionality
   - Pagination for large lists
   - Export data (CSV/PDF)
   - Analytics and reports

3. **Security**
   - Role-based access control
   - Session management
   - CSRF protection
   - Input validation and sanitization

4. **User Experience**
   - Toast notifications for actions
   - Confirmation dialogs for delete
   - Drag-and-drop for reordering
   - Bulk operations
   - Keyboard shortcuts

## Usage Instructions

1. Navigate to `/admin` in your browser
2. Enter credentials (admin/admin123)
3. Use sidebar to navigate between sections
4. Click "+ Add [Item]" buttons to create new records
5. Use Edit/Delete buttons on cards to modify records
6. Forms have Cancel buttons to return to list view

## Notes
- Currently uses in-memory state (data resets on refresh)
- Designed as a starting point for full implementation
- Easy to extend with new management sections
- All components follow Kobweb best practices

