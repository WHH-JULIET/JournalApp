# 🛡️ Rescue5 Setup Guide

## Quick Start

### 1. Install Flutter
```bash
# Download from: https://flutter.dev/docs/get-started/install
# Add to PATH: C:\flutter\bin
```

### 2. Run the App
```bash
cd Rescue5
flutter pub get
flutter run -d chrome
```

### 3. Build for Android
```bash
flutter build apk --release
```

## Easy Scripts

- **`run.bat`** - Choose web/Android/device
- **`deploy.bat`** - Build and deploy options
- **`create_branch.bat`** - Create new feature branch

## Features

✅ One-tap SOS alerts  
✅ Real-time location tracking  
✅ Smart detection (shake, fall, scream)  
✅ Emergency contacts management  
✅ Admin dashboard  
✅ Voice commands  
✅ Geofencing  

## File Structure

```
lib/
├── main.dart          # App entry
├── screens/           # UI screens
├── services/          # Core logic
├── models/            # Data models
└── utils/             # Helpers
```

## Need Help?

- Check `README.md` for full documentation
- Run `flutter doctor` to verify setup
- Use GitHub Issues for bugs

**Emergency contacts: 100 (Police), 101 (Fire), 108 (Ambulance)**