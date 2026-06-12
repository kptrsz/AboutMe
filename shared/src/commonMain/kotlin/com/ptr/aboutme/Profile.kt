package com.ptr.aboutme

data class Profile(
    val name: String,
    val role: String,
    val bio: String,
    val skills: List<String>,
    val projects: List<Project>,
    val links: List<Link>,
)

data class Project(
    val name: String,
    val period: String,
    val description: String,
)

data class Link(
    val label: String,
    val value: String,
)

// Edit this to make the app yours.
val profile = Profile(
    name = ".ptr",
    role = "Android / Kotlin developer",
    bio = "Android developer who started out with XML layouts and databinding " +
            "and never stopped poking at what Kotlin can do. This app is my " +
            "playground for Kotlin Multiplatform: one Compose UI running on " +
            "Android, iOS and the desktop.",
    skills = listOf(
        "Kotlin",
        "Compose Multiplatform",
        "Jetpack Compose",
        "Android",
        "Gradle",
        "Material 3",
    ),
    projects = listOf(
        Project(
            name = "AboutMe, multiplatform edition",
            period = "2026",
            description = "This very app. Shared Compose UI in a single module, " +
                    "thin Android, iOS and desktop entry points around it.",
        ),
        Project(
            name = "AboutMe, the original",
            period = "2019",
            description = "Where this repo started: a single screen Android app " +
                    "built with databinding, back when that was the hot new thing.",
        ),
    ),
    links = listOf(
        Link("GitHub", "github.com/kptrsz"),
        Link("Email", "kptr92@gmail.com"),
    ),
)
