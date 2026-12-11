package com.example.data.content

import com.example.data.model.SkillCourse

object CoursesCatalog {
    val allCourses: List<SkillCourse> by lazy {
        CoursesCatalogPart1.courses + CoursesCatalogPart2.courses + CoursesCatalogPart3.courses
    }

    fun findById(id: String): SkillCourse? = allCourses.find { it.id == id }
}
