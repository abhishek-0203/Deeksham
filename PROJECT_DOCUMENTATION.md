# Deeksham College Website - Kobweb Static Site

A comprehensive, modern, and fully responsive college website built using Kobweb (Kotlin + Compose for Web).

## 🎯 Project Overview

This is a complete college website with modern UI/UX, student-centric modules, and administrative features. The website is built as a static site using Kobweb, which compiles Kotlin code to JavaScript for high-performance web applications.

## ✨ Features Implemented

### Website Pages
- ✅ **Home Page** - Modern banner with quick links, statistics, and feature highlights
- ✅ **About College** - Vision, mission, core values, and achievements
- ✅ **Admissions** - Admission process, eligibility, documents, and online enquiry form
- ✅ **Faculty Profiles** - Complete faculty directory with filtering by department
- ✅ **Courses/Departments** - Course listings with details
- ✅ **Infrastructure** - Comprehensive facilities showcase
- ✅ **Gallery** - Image and video gallery with category filtering
- ✅ **Events & Announcements** - Event listings with category filters
- ✅ **Placements** - Statistics, top recruiters, training programs
- ✅ **Research & Publications** - Research areas, centers, publications
- ✅ **Contact Us** - Contact form, office information, map integration placeholder

### Data Models
Created comprehensive data models for:
- Courses
- Faculty
- Departments
- Events
- News Items
- Gallery Items
- Testimonials
- Placement Records
- Admission Enquiries
- Board Members
- Infrastructure
- Publications

### Navigation
- Updated navigation header with all main menu items
- Responsive mobile menu
- Color mode toggle (Light/Dark themes)

## 📁 Project Structure

```
Deeksham/
├── site/
│   ├── src/
│   │   └── jsMain/
│   │       └── kotlin/
│   │           └── edu/
│   │               └── collage/
│   │                   └── deeksham/
│   │                       ├── models/
│   │                       │   └── ContentModels.kt
│   │                       ├── components/
│   │                       │   ├── layouts/
│   │                       │   ├── sections/
│   │                       │   └── widgets/
│   │                       ├── pages/
│   │                       │   ├── Index.kt (Home)
│   │                       │   ├── About.kt
│   │                       │   ├── Admissions.kt
│   │                       │   ├── Faculty.kt
│   │                       │   ├── Infrastructure.kt
│   │                       │   ├── Events.kt
│   │                       │   ├── Gallery.kt
│   │                       │   ├── Placements.kt
│   │                       │   ├── Contact.kt
│   │                       │   ├── Research.kt
│   │                       │   └── courses/
│   │                       │       └── CoursesList.kt
│   │                       ├── AppEntry.kt
│   │                       ├── AppStyles.kt
│   │                       └── SiteTheme.kt
│   └── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## 🚀 Getting Started

### Prerequisites
- JDK 11 or higher
- Kotlin 1.9+
- Node.js (for npm dependencies)

### Installation
```bash
# Clone the repository
cd Deeksham

# Run the development server
./gradlew kobwebStart -t

# In another terminal, run the app
./gradlew kobwebRun
```

### Build for Production
```bash
./gradlew kobwebExport
```

The exported static site will be available in `.kobweb/site/` directory.

## 🎨 Design Features

### Responsive Design
- Mobile-first approach
- Breakpoints for tablets and desktops
- Hamburger menu for mobile devices
- Flexible grid layouts

### Modern UI/UX
- Gradient backgrounds
- Card-based layouts
- Smooth transitions
- Box shadows and depth
- Icon support (using emojis for simplicity)
- Color mode support (Light/Dark themes)

### Accessibility
- Semantic HTML
- Keyboard navigation
- ARIA labels (to be enhanced)
- Readable typography

## 📝 Pages Description

### 1. Home Page (`Index.kt`)
- Hero section with college tagline
- Statistics cards (years, students, faculty, placement rate)
- Quick links to main sections
- Why Choose Us section with features

### 2. About Page (`About.kt`)
- College introduction
- Vision & Mission statements
- Core values
- Achievements and recognitions

### 3. Admissions Page (`Admissions.kt`)
- 4-step admission process
- Important dates
- Eligibility criteria for different programs
- Required documents checklist
- Online enquiry form
- Contact information

### 4. Faculty Page (`Faculty.kt`)
- Faculty directory
- Department-wise filtering
- Detailed faculty profiles with:
  - Qualifications
  - Specialization
  - Experience
  - Contact information
  - Publications

### 5. Infrastructure Page (`Infrastructure.kt`)
- Academic blocks
- State-of-the-art laboratories
- Central library
- Sports complex
- Hostel facilities
- Cafeteria
- Transportation
- Medical center
- Auditorium
- IT infrastructure
- Security
- Green campus initiatives

### 6. Events Page (`Events.kt`)
- Upcoming events listing
- Category filters (technical, cultural, sports, academic)
- Event details with date, time, venue
- Event descriptions

### 7. Gallery Page (`Gallery.kt`)
- Image and video gallery
- Category filtering
- Type filtering (images/videos)
- Responsive grid layout
- Placeholder images (to be replaced with actual images)

### 8. Placements Page (`Placements.kt`)
- Placement statistics
- Top recruiters by category
- Recent placement records
- Placement process timeline
- Training and support programs

### 9. Research Page (`Research.kt`)
- Research focus areas
- Research centers and labs
- Recent publications
- Research impact statistics
- Industry and academic collaborations
- Funding information

### 10. Contact Page (`Contact.kt`)
- Contact information (address, phone, email, hours)
- Contact form
- Social media links
- Google Maps integration placeholder

## ⚠️ Known Issues & Next Steps

### Compilation Errors
The code has some Kobweb API usage issues that need to be fixed:

1. **Import corrections** - Some helper functions and extensions need proper imports
2. **CSS Property usage** - Some CSS properties are being used incorrectly
3. **Form handling** - Form submission handlers need proper Kobweb syntax
4. **Color/Style references** - Some color and style references need adjustment

### Recommended Fixes
1. Add proper CSS utility functions
2. Fix `auto` margin references (use `margin(leftRight = 0.px)` with `display(DisplayStyle.Flex)`)
3. Update `textAlign`, `fontWeight`, `cursor` usage with proper Kobweb API
4. Fix form `onSubmit` handlers
5. Update `boxShadow` API usage
6. Fix `border` property usage in forms

## 🔧 Technical Stack

- **Framework**: Kobweb (Kotlin Multiplatform for Web)
- **Language**: Kotlin 1.9+
- **UI**: Compose for Web
- **Styling**: CSS-in-Kotlin with Kobweb Silk
- **Serialization**: kotlinx.serialization
- **Build Tool**: Gradle with Kotlin DSL

## 📦 Dependencies

Key dependencies used:
- Kobweb Core & Compose
- Kobweb Silk (component library)
- Kotlin Compose HTML
- kotlinx-serialization
- kotlinx-coroutines

## 🎯 Future Enhancements

### Phase 2 - Admin Dashboard
- [ ] Admin login and authentication
- [ ] Content management system
- [ ] Course management
- [ ] Faculty profile management
- [ ] News and events management
- [ ] Gallery management
- [ ] Admission enquiry management
- [ ] Analytics dashboard

### Phase 3 - Advanced Features
- [ ] Student portal
- [ ] Online fee payment
- [ ] Digital library integration
- [ ] Live chat support (WhatsApp integration)
- [ ] Newsletter subscription
- [ ] Multi-language support
- [ ] PWA (Progressive Web App) features
- [ ] Advanced SEO optimization
- [ ] Google Analytics integration
- [ ] Social media feed integration

### Phase 4 - Backend Integration
- [ ] REST API development
- [ ] Database setup (PostgreSQL/MongoDB)
- [ ] File upload and storage (images, documents)
- [ ] Email service integration
- [ ] Payment gateway integration
- [ ] SSL certificate setup
- [ ] CDN integration for assets
- [ ] Backup and disaster recovery

## 📊 Data Files (To Be Created)

Create JSON files in `site/src/jsMain/resources/json/`:
- `courses.json` - Course data
- `faculty.json` - Faculty profiles
- `events.json` - Events and announcements
- `gallery.json` - Gallery items
- `placements.json` - Placement records
- `publications.json` - Research publications

## 🎨 Assets Required

### Images
- College logo
- Building/campus photos
- Faculty photos
- Event photos
- Infrastructure images
- Student activity images

### Icons
- Currently using emoji icons
- Can be replaced with SVG icons or icon library

## 📱 Responsive Breakpoints

- **Mobile**: < 768px
- **Tablet**: 768px - 1023px
- **Desktop**: ≥ 1024px

## 🌈 Color Scheme

The site uses Kobweb's built-in color palette system with light/dark mode support:
- Primary: Blue (#4287f5)
- Secondary: Purple (#8b5cf6)
- Accent: Customizable based on theme
- Background: Light/Dark mode adaptive

## 📄 License

This project is created for Deeksham College. All rights reserved.

## 👥 Contributors

- Initial Development: AI-assisted development

## 📞 Support

For issues and questions:
- Email: dev@deeksham.edu.in
- GitHub Issues: [Create an issue]

---

## Quick Reference

### Running the Dev Server
```bash
./gradlew kobwebStart -t
# In separate terminal:
./gradlew kobwebRun
```

### Building for Production
```bash
./gradlew kobwebExport --notLiveReload
```

### Adding a New Page
1. Create a new file in `pages/` directory
2. Annotate with `@Page` and `@Layout`
3. Add `@InitRoute` function for page data
4. Update navigation in `NavHeader.kt`

### Adding a New Component
1. Create in `components/widgets/` or `components/sections/`
2. Make it `@Composable`
3. Import and use in pages

---

**Built with ❤️ using Kobweb and Kotlin**

