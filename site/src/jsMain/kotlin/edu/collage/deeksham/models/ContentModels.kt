package edu.collage.deeksham.models

import kotlinx.serialization.Serializable

@Serializable
data class Course(
    val slug: String,
    val title: String,
    val summary: String? = null,
    val description: String? = null,
    val duration: String? = null,
    val credits: Int? = null,
    val eligibility: String? = null,
    val tags: List<String> = emptyList(),
    val faculty: List<String> = emptyList(),
    val image: String? = null,
    val departmentId: String? = null
)

@Serializable
data class Faculty(
    val id: String,
    val name: String,
    val designation: String,
    val department: String,
    val qualifications: List<String> = emptyList(),
    val specialization: String? = null,
    val experience: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val image: String? = null,
    val publications: List<String> = emptyList()
)

@Serializable
data class Department(
    val id: String,
    val name: String,
    val description: String,
    val head: String? = null,
    val courses: List<String> = emptyList(),
    val image: String? = null
)

@Serializable
data class Event(
    val id: String,
    val title: String,
    val description: String,
    val date: String,
    val time: String? = null,
    val venue: String? = null,
    val image: String? = null,
    val category: String = "general" // academic, cultural, sports, technical
)

@Serializable
data class NewsItem(
    val id: String,
    val title: String,
    val content: String,
    val date: String,
    val image: String? = null,
    val category: String = "general"
)

@Serializable
data class GalleryItem(
    val id: String,
    val title: String,
    val description: String? = null,
    val url: String,
    val type: String = "image", // image or video
    val category: String = "general",
    val date: String
)

@Serializable
data class Testimonial(
    val id: String,
    val name: String,
    val batch: String,
    val course: String,
    val content: String,
    val image: String? = null,
    val currentPosition: String? = null
)

@Serializable
data class PlacementRecord(
    val id: String,
    val studentName: String,
    val course: String,
    val company: String,
    val package_: String,
    val year: String,
    val image: String? = null
)

@Serializable
data class AdmissionEnquiry(
    val name: String,
    val email: String,
    val phone: String,
    val course: String,
    val message: String,
    val timestamp: String
)

@Serializable
data class BoardMember(
    val id: String,
    val name: String,
    val position: String,
    val description: String? = null,
    val image: String? = null,
    val order: Int = 0
)

@Serializable
data class Infrastructure(
    val id: String,
    val name: String,
    val description: String,
    val facilities: List<String> = emptyList(),
    val images: List<String> = emptyList()
)

@Serializable
data class Publication(
    val id: String,
    val title: String,
    val authors: List<String>,
    val journal: String? = null,
    val year: String,
    val doi: String? = null,
    val link: String? = null,
    val facultyId: String? = null
)

