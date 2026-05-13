allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// تعديل مسار الـ Build ليكون داخل مجلد المشروع لضمان استقرار الـ Metadata
val newBuildDir: Directory = rootProject.layout.buildDirectory.get()

subprojects {
    // إزالة تغيير المسار الخارجي لضمان توافق Gradle 8+
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}

subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}