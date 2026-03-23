# Recipe Finder App 🍽️

A Kotlin Android app built with Jetpack Compose that consumes a JSON Server API to browse, explore, and save favourite recipes.

---

## 🏗️ Architecture

```
MVVM + Clean Architecture
├── UI Layer       → Jetpack Compose Screens
├── ViewModel      → StateFlow, Hilt, Coroutines
├── Repository     → Single source of truth
├── Remote         → Retrofit + OkHttp
└── Local          → Room DB + DataStore
```

---

## ✅ Features Implemented

| Feature | Status |
|---|---|
| Onboarding screens (3 pages, skip/next) | ✅ |
| Home: popular meals, random suggestion, categories, areas | ✅ |
| Bottom navigation (Home / Explore / Favourites) | ✅ |
| Explore: filter chips by category, meal list | ✅ |
| Meal detail: full info, ingredients, instructions, YouTube | ✅ |
| Favourite / unfavourite from detail screen | ✅ |
| Favourites screen: Room DB, swipe-to-delete | ✅ |
| Navigate from Home categories → Explore with filter | ✅ |
| Dark mode support | ✅ |

---

## ⚙️ Tech Stack

- **Kotlin** — primary language
- **Jetpack Compose** — UI
- **MVVM** — architecture pattern
- **Hilt** — dependency injection
- **Coroutines + StateFlow** — async + reactive state
- **Retrofit + OkHttp** — REST API
- **Room** — local database for favourites
- **DataStore** — onboarding state persistence
- **Coil** — image loading
- **Navigation Compose** — screen navigation

---

## 📁 Project Structure

```
app/src/main/java/com/recipe/app/
├── RecipeApp.kt                    ← Hilt Application class
├── MainActivity.kt
├── data/
│   ├── local/
│   │   ├── RecipeDatabase.kt       ← Room database
│   │   ├── dao/FavouriteDao.kt
│   │   └── entity/FavouriteMealEntity.kt
│   ├── remote/
│   │   ├── api/MealApi.kt          ← Retrofit interface
│   │   └── dto/Dtos.kt             ← API response models
│   └── repository/MealRepository.kt
├── di/
│   └── AppModule.kt                ← Hilt DI module
├── domain/
│   └── model/Models.kt             ← Domain models
├── ui/
│   ├── components/Components.kt    ← Shared composables
│   ├── navigation/AppNavGraph.kt   ← Nav graph + bottom nav
│   ├── screens/
│   │   ├── onboarding/
│   │   ├── home/
│   │   ├── explore/
│   │   ├── detail/
│   │   └── favourites/
│   └── theme/Theme.kt
└── utils/PreferencesManager.kt     ← DataStore wrapper
```

---

