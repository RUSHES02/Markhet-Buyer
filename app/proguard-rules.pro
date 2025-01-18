# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

-keep class enp.oneroot.marketplace.authentication.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.authentication.data.remote.request.* { *; }
-keep class enp.oneroot.marketplace.bookings.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.bookings.data.remote.request.* { *; }
-keep class enp.oneroot.marketplace.calls.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.calls.data.remote.request.* { *; }
-keep class enp.oneroot.marketplace.home.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.home.data.remote.request.* { *; }
-keep class enp.oneroot.marketplace.priceControl.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.priceControl.data.remote.request.* { *; }
-keep class enp.oneroot.marketplace.profile.data.remote.dto.* { *; }
-keep class enp.oneroot.marketplace.profile.data.remote.request.* { *; }

-dontwarn org.slf4j.impl.StaticLoggerBinder

