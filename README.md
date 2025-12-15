# 🎓 Deeksham College Website

A modern, responsive, and comprehensive college website built with **Kobweb** (Kotlin for Web).

![Kobweb](https://img.shields.io/badge/Kobweb-0.16.0-blue)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-purple)
![License](https://img.shields.io/badge/License-Private-red)

## 🌟 Overview

Deeksham College website is a full-featured, modern web application designed to showcase the college's academic excellence, infrastructure, faculty, and student life. Built using cutting-edge web technologies, it provides an excellent user experience across all devices.

## ✨ Key Features

- 🎨 **Modern UI/UX** - Clean, professional design with smooth animations
- 📱 **Fully Responsive** - Perfect on mobile, tablet, and desktop
- 🌓 **Dark Mode** - Built-in light and dark theme support
- ⚡ **Fast Performance** - Static site generation for optimal speed
- 🔍 **SEO Ready** - Structured for search engine optimization
- ♿ **Accessible** - Following web accessibility standards
- 🎯 **User-Centric** - Easy navigation and intuitive interface

## 📚 Documentation

- **[Implementation Summary](IMPLEMENTATION_SUMMARY.md)** - Complete overview of what's been built
- **[Project Documentation](PROJECT_DOCUMENTATION.md)** - Detailed technical documentation
- **[Features Checklist](FEATURES_CHECKLIST.md)** - Complete feature tracking
- **[TODO](TODO.md)** - Upcoming tasks and improvements

## 🚀 Quick Start

### Prerequisites

- JDK 11 or higher
- Kotlin 1.9+
- Node.js (for npm dependencies)

### Installation

```bash
# Clone the repository
git clone <repository-url>
cd Deeksham

# Run development server (watch mode)
./gradlew kobwebStart -t

# In another terminal, run the application
./gradlew kobwebRun
```

Visit `http://localhost:8080` to view the site.

### Build for Production

```bash
./gradlew kobwebExport --notLiveReload
```

The static site will be generated in `.kobweb/site/` directory.

## 📱 Pages

| Page | Route | Status |
|------|-------|--------|
| Home | `/` | ✅ |
| About | `/about` | ✅ |
| Admissions | `/admissions` | ✅ |
| Faculty | `/faculty` | ✅ |
| Courses | `/courses` | ✅ |
| Infrastructure | `/infrastructure` | ✅ |
| Gallery | `/gallery` | ✅ |
| Events | `/events` | ✅ |
| Placements | `/placements` | ✅ |
| Research | `/research` | ✅ |
| Contact | `/contact` | ✅ |

## 🏗️ Tech Stack

- **Framework**: [Kobweb](https://github.com/varabyte/kobweb) - Full-stack web framework
- **Language**: Kotlin 1.9+
- **UI**: Compose for Web
- **Styling**: CSS-in-Kotlin with Kobweb Silk
- **Serialization**: kotlinx.serialization
- **Build**: Gradle with Kotlin DSL

## 📂 Project Structure

```
Deeksham/
├── site/
│   ├── src/jsMain/
│   │   ├── kotlin/edu/collage/deeksham/
│   │   │   ├── models/          # Data models
│   │   │   ├── components/      # Reusable components
│   │   │   │   ├── layouts/     # Layout components
│   │   │   │   ├── sections/    # Section components
│   │   │   │   └── widgets/     # Widget components
│   │   │   ├── pages/           # Page components
│   │   │   ├── AppEntry.kt      # Application entry point
│   │   │   ├── AppStyles.kt     # Global styles
│   │   │   └── SiteTheme.kt     # Theme configuration
│   │   └── resources/           # Static resources
│   └── build.gradle.kts         # Build configuration
├── gradle/                      # Gradle wrapper
├── IMPLEMENTATION_SUMMARY.md    # What's been built
├── PROJECT_DOCUMENTATION.md     # Technical docs
├── FEATURES_CHECKLIST.md        # Feature tracking
├── TODO.md                      # Next steps
└── README.md                    # This file
```

## 🎨 Design System

### Colors
- **Primary**: Blue (#4287f5)
- **Secondary**: Purple (#8b5cf6)
- **Accent**: Theme-based
- **Background**: Light/Dark adaptive

### Breakpoints
- **Mobile**: < 768px
- **Tablet**: 768px - 1023px
- **Desktop**: ≥ 1024px

### Typography
- **Headings**: 1.3rem - 3rem
- **Body**: 0.9rem - 1.2rem
- **Font Stack**: System fonts for optimal performance

## 📊 Current Status

### Phase 1: Core Website (75% Complete) 🚀

**Recent Updates (Dec 13, 2024):**
- ✅ Created utility helpers for common Kobweb operations
- ✅ Fixed Home page (Index.kt) - fully functional
- ✅ Created sample courses.json data file
- ⚠️ 10 pages remaining to fix (similar issues)

**Completed:**
- ✅ 11 main pages implemented
- ✅ Responsive design
- ✅ Modern UI/UX
- ✅ Data models created
- ✅ Home page fully functional
- ✅ Utility helpers created

**In Progress:**
- ⏳ Fixing compilation errors in remaining pages
- ⏳ Creating sample JSON data files
- ⏳ Testing pages in browser

**Next Steps:**
- [ ] Fix About.kt
- [ ] Fix Infrastructure.kt
- [ ] Fix remaining 8 pages
- [ ] Create all JSON data files
- [ ] Test complete flow
- [ ] Deploy Phase 1

### Phase 2: Admin Dashboard (Planned)
- Content management system
- User authentication
- CRUD operations
- Analytics dashboard

### Phase 3: Advanced Features (Future)
- Student portal
- Online payments
- Mobile applications
- API development

## 🛠️ Development

### Adding a New Page

1. Create a new file in `pages/` directory:

```kotlin
@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun MyPage() {
    // Your page content
}
```

2. Add route initialization:

```kotlin
@InitRoute
fun initMyPage(ctx: InitRouteContext) {
    ctx.data.add(PageLayoutData("My Page"))
}
```

3. Update navigation in `NavHeader.kt`

### Creating a Component

```kotlin
@Composable
fun MyComponent() {
    Div(Modifier.padding(1.cssRem).toAttrs()) {
        SpanText("Hello World")
    }
}
```

## 🐛 Known Issues

1. **Compilation Errors** - Some Kobweb API usages need correction
2. **Sample Data** - Currently hardcoded, needs JSON files
3. **Images** - Placeholder images to be replaced
4. **Forms** - Backend integration needed for submission

See [TODO.md](TODO.md) for complete list.

## 📈 Roadmap

### Immediate (Week 1)
- [ ] Fix compilation errors
- [ ] Create sample data files
- [ ] Add missing pages
- [ ] Test responsiveness

### Short-term (Month 1)
- [ ] SEO optimization
- [ ] Google Analytics
- [ ] Form backend
- [ ] Real content and images

### Medium-term (Quarter 1)
- [ ] Admin dashboard
- [ ] Content management
- [ ] User authentication
- [ ] Database integration

### Long-term (Year 1)
- [ ] Student portal
- [ ] Mobile apps
- [ ] Payment integration
- [ ] Advanced features

## 🤝 Contributing

This is a private project for Deeksham College. For internal contributions:

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Submit for review

## 📝 License

Private - All rights reserved by Deeksham College

## 👥 Team

- **Development**: AI-assisted development
- **Design**: Modern, user-centric approach
- **Content**: To be provided by college

## 📞 Contact

For questions or support:
- **Email**: dev@deeksham.edu.in
- **Website**: [deeksham.edu.in](https://deeksham.edu.in)

## 🙏 Acknowledgments

- Built with [Kobweb](https://github.com/varabyte/kobweb) by Varabyte
- Powered by [Kotlin](https://kotlinlang.org/)
- UI inspired by modern web design principles

---

**Version**: 1.0.0 (Beta)  
**Last Updated**: December 13, 2024  
**Status**: Development Phase

---

Made with ❤️ using Kotlin and Kobweb

