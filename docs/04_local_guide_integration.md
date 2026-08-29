# 📍 04: Google Maps Local Guide & Deep Link Integration

Learn how to connect custom Android apps directly to Google Maps Platform services and your Local Guide Contributor profile.

---

## 1. Google Maps Navigation Intent
Launch turn-by-turn driving directions from anywhere in your app:

```kotlin
fun launchNavigation(context: Context, lat: Double, lng: Double) {
    val uri = Uri.parse("google.navigation:q=$lat,$lng&mode=d")
    val intent = Intent(Intent.ACTION_VIEW, uri).apply {
        setPackage("com.google.android.apps.maps")
    }
    context.startActivity(intent)
}
```

---

## 2. Linking to Google Maps Contributor Profile
Direct users to your Google Maps Local Guide reviews, panoramas, and photo contributions:

```kotlin
val contributorUrl = "https://www.google.com/maps/contrib/113942925087551181722"
val intent = Intent(Intent.ACTION_VIEW, Uri.parse(contributorUrl))
context.startActivity(intent)
```
