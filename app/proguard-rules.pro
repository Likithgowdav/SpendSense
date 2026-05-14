# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in C:\Users\likit\AppData\Local\Android\Sdk/tools/proguard/proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.

# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Add any custom rules here.
-keep class com.spendsense.data.local.entities.** { *; }
-keep class com.spendsense.data.local.database.** { *; }
