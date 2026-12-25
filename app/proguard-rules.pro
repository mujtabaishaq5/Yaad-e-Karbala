# Room / WorkManager generated implementations
-keep class * extends androidx.room.RoomDatabase { <init>(); }
-keep class **WorkDatabase_Impl { <init>(); }
-keepclassmembers class * extends androidx.room.RoomDatabase {
    public <init>();
}

-keep class androidx.work.** { *; }
-dontwarn androidx.work.**
