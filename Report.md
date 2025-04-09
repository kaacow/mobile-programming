-Describe all your learning outputs, your observations
-Add screenshots of the obfuscated codes, deobfuscated codes (after loading mapping files)
-Add the proguard lines you have added to fix the issue

## Obfuscated codes (Apk analyzer)
![img1](https://github.com/user-attachments/assets/a2845e6c-6cee-47a0-9f27-5621c79d4a5d)

## Deobfuscated codes after loading mapping files  (Apk analyzer)
![img2](https://github.com/user-attachments/assets/93411077-7d0e-49b6-b811-b0c31595daa1)

# Added ProGuard Rules
## For Retrofit
-keepattributes Signature // preserves generic type details for Retrofit  
-keepattributes *Annotation* // retains annotations used in Retrofit API calls  
-keep class retrofit2.** { *; } // retains all classes and members in Retrofit  
-keepclasseswithmembers class * {
@retrofit2.http.* <methods>;
} // retains classes containing Retrofit HTTP method annotations

## For OkHttp
-dontwarn okhttp3.** // suppresses warnings related to OkHttp  
-dontwarn okio.** // suppresses warnings for Okio  
-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase // keeps the class name used for
domain rules

## For Moshi
-dontwarn javax.annotation.Nullable // suppresses warnings for missing @Nullable annotations  
-dontwarn javax.annotation.ParametersAreNonnullByDefault // suppresses warnings for missing 
@ParametersAreNonnullByDefault annotations

# Observations
I investigated how APK obfuscation works using ProGuard and R8, which help shrink the app size, 
improve runtime performance, and hide code logic to make reverse engineering more difficult.

Enabling obfuscation in `build.gradle` often resulted in app crashes due to missing rules for 
libraries like Retrofit and OkHttp. However, R8 usually includes these libraries with their required
rules automatically. To fix the issues, I manually added ProGuard rules for Retrofit, OkHttp, and 
Moshi to the `proguard-rules.pro` file, using official documentation as a reference.

After rebuilding the APK with the updated rules, important classes and annotations were preserved as
needed.

When inspecting the APK, I observed that many classes from the domain, data, and presentation layers
had been renamed to short, unreadable identifiers (like `a`, `b`, etc.), and much of the code was 
optimized and inlined. Some classes were not obfuscated—particularly those explicitly excluded via
ProGuard rules—such as Retrofit interfaces and annotated models. These were preserved due to their 
reliance on runtime reflection, which would break if names or structures were altered.

I used ProGuard mapping files (`mapping.txt`, `seed.txt`, and `usage.txt`) within Android Studio’s 
APK Analyzer to trace back the obfuscated code to its original form, and to identify which classes
and methods were removed or retained. This helped illustrate how disabling obfuscation entirely can 
leave the application vulnerable to reverse engineering.
