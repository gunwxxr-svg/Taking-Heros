-keep class com.x.talkingheros.audio.SoundTouchNative { *; }
-keepclasseswithmembernames class * {
    native <methods>;
}
-keep class com.google.android.gms.ads.** { *; }
-dontwarn com.google.android.gms.ads.**
