# Saison ProGuard Rules
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Room entities
-keep class takagi.ru.saison.data.local.database.entities.** { *; }

# Kotlin Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class takagi.ru.saison.**$$serializer { *; }
-keepclassmembers class takagi.ru.saison.** {
    *** Companion;
}
-keepclasseswithmembers class takagi.ru.saison.** {
    kotlinx.serialization.KSerializer serializer(...);
}
