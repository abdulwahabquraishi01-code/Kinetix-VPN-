# Kinetix VPN — Android app starter

Company: Kinetix Digital PVT LTD  
Application ID: `com.kinetix.vpn`  
Version: `0.1.0`

## What is included
- Native Android Kotlin app.
- Home screen with Kinetix VPN branding.
- Server picker with planned locations.
- Connection status and clear setup messaging.
- Settings/about screen.
- No account registration or tracking SDKs.

## Important: this is not yet a working VPN
The app is an Android UI starter. It does not create a VPN tunnel or route traffic. Server locations are examples only and are marked as not configured. Real connectivity requires:
1. An authorized VPN gateway, such as a properly configured WireGuard server.
2. A secure per-device client configuration.
3. Integration of the WireGuard Android tunnel library and Android VPN permission flow.
4. Testing for DNS, IPv4/IPv6, reconnects, and traffic leaks.

Never put private keys or a shared WireGuard client configuration in the APK, website, or public repository.

## Open in Android Studio
1. Extract this ZIP.
2. Open the `KinetixVPN-Android-App` folder in Android Studio.
3. Allow Gradle sync and install the requested Android SDK if prompted.
4. Run on an Android device or emulator.

The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21 and compile SDK 35. Android Studio may need to download dependencies.

## Phone-only note
Acode is useful for editing source files, but it does not compile a native Android Studio project by itself. Building an APK requires Android Studio or a compatible Android build environment.
