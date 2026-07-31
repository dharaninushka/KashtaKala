# 🪵 Kashta-Kala
### Digital Design Catalog for Local Carpenters
> Android App Development using GenAI — Self-Employment Track

---

## What is Kashta-Kala?

Kashta-Kala ("Wood Art" in Kannada) is an offline-first Android application that helps local carpenters and furniture makers in small towns professionally showcase modern furniture designs, calculate accurate material requirements, and generate price quotes - all from their phone, without needing internet.

---

## The Problem

Skilled carpenters in small towns lose customers to large furniture showrooms not because of quality, but because they can't **show** what they can build. They rely on:
- Old printed catalogs or verbal descriptions
- Manual wood estimation on paper (inaccurate, wasteful)
- Verbal price quotes with no documentation (leads to disputes)

Kashta-Kala fixes all three.

---

## Features

| Feature | Description |
|---|---|
| 🖼 Design Catalog | Browse 10+ modern furniture designs in a 2-column grid |
| ❤️ Favourites | Heart any design — persists across app restarts via Room DB |
| 🔍 Filter | Toggle between All designs and Favourites only |
| 📐 Material Estimator | Input dimensions + wood type → get area, board count, and cost |
| 💰 Price Quote | Add labour + profit margin → save complete quote to database |
| 📁 Saved Quotes | View all past quotes with customer name, cost, and date |
| 📸 My Portfolio | Add photos of finished work from camera or gallery |
| ✈️ Fully Offline | Every feature works without internet connection |

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Primary development language |
| XML + Material Design 3 | UI layouts and components |
| Room Database (SQLite) | Local persistence for quotes and favourites |
| RecyclerView + GridLayoutManager | Design catalog and quotes list |
| Glide | Efficient image loading and caching |
| ImagePicker (ActivityResultContracts) | Portfolio photo capture |
| MVVM Architecture | Separation of concerns |
| Gradle 8.9 | Build system (Java 21 compatible) |

---

## Project Structure

```
KashtaKala/
├── app/src/main/
│   ├── java/com/kashtakala/app/
│   │   ├── activities/       # MainActivity, SplashActivity, DesignDetailActivity, QuoteDetailActivity
│   │   ├── fragments/        # CatalogFragment, EstimatorFragment, QuotesFragment, PortfolioFragment
│   │   ├── adapters/         # DesignAdapter, QuoteAdapter, PortfolioAdapter
│   │   ├── models/           # Design, Quote, FavouriteDesign
│   │   ├── database/         # AppDatabase, QuoteDao, FavouriteDao
│   │   └── utils/            # WoodCalculator (all math logic)
│   ├── res/
│   │   ├── layout/           # All XML UI files
│   │   ├── drawable/         # Design images + icons
│   │   ├── values/           # Colors, strings, themes
│   │   └── menu/             # Bottom navigation menu
│   └── AndroidManifest.xml
├── gradle/wrapper/
│   └── gradle-wrapper.properties   # Gradle 8.9
├── gradle.properties               # AndroidX enabled
└── README.md
```

---

## How the Estimator Works

The material estimator uses standard carpentry geometry formulas:

**Wardrobe / Cabinet:**
```
Area = 2(H×W) + 2(H×L) + 2(L×W)
```

**Bed Frame:**
```
Area = (L×W) + 2(H×L) + 2(H×W)
```

All results include a **10% waste buffer** for off-cuts and saw kerf.

**Board count:** `ceil((area × 1.10) / 32)` — standard 8×4 ft board = 32 sq.ft

**Example — Wardrobe 6ft × 2ft × 7ft, Teak @ ₹450/sq.ft:**
```
Area         = 136 sq.ft
Boards       = 5
Material cost = ₹67,320
```

---

## Wood Types Supported

| Wood | Default Rate |
|---|---|
| Teak | ₹450/sq.ft |
| Mango Wood | ₹220/sq.ft |
| Plywood (BWR) | ₹95/sq.ft |
| MDF | ₹70/sq.ft |
| Pine | ₹150/sq.ft |

---

## Setup Instructions

1. Clone or download the project
2. Open Android Studio → **File → Open** → select the `KashtaKala` folder
3. Wait for Gradle sync to complete
4. Connect a device (USB Debugging ON) or start an emulator
5. Hit ▶ **Run**

**Requirements:**
- Android Studio Hedgehog or newer
- JDK 17 or 21
- Android SDK API 26+
- Gradle 8.9 (auto-downloaded via wrapper)

---

## Database Schema

**quotes table**
```
id            INTEGER  PRIMARY KEY AUTOINCREMENT
customerName  TEXT
furnitureType TEXT
woodType      TEXT
materialCost  REAL
labourCost    REAL
profitPercent REAL
totalCost     REAL
timestamp     INTEGER
notes         TEXT
```

**favourite_designs table**
```
designId    INTEGER  PRIMARY KEY
designName  TEXT
category    TEXT
```

---

## Future Improvements

- [ ] WhatsApp quote sharing via Android Intent
- [ ] PDF quote export
- [ ] Custom wood rate editor
- [ ] Swipe to delete quotes
- [ ] Category filter chips in catalog
- [ ] Kannada language support
- [ ] Cloud backup via Firebase (optional, on demand)

---

## Impact

- Targets 2.5M+ informal carpenters across Karnataka and rural India
- Reduces wood wastage by up to 10% through accurate estimation
- Eliminates post-delivery disputes with documented, timestamped quotes
- Zero running cost — no server, no subscription, no internet required
- Works on any Android 8.0+ device including low-cost smartphones

---

## License

Built for educational purposes as part of the Android App Development using GenAI internship program — 2025.
