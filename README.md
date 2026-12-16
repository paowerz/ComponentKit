# ComponentKit

A small Jetpack Compose UI kit built for **Laboratory Activity 3: Reusable, Material 3-Themed Component Set** (ITEW4 – Mobile Programming 2).

The app has one showcase screen with a dynamic-color switch, a text field, a search bar, buttons, a status chip and an expandable card.

**Author:** CHANGE ME (your full name)
**Section:** CHANGE ME (your section)

## Features

- **Custom Material 3 theme** with custom typography and shapes, in light and dark mode.
- **Dynamic color** on Android 12+ (API 31+), with a safe fallback to the brand colors on older phones.
- **Four reusable components:** `KitButton`, `KitTextField`, `StatusChip`, `KitCard`.
- **Animations:** chip color fade (`animateColorAsState`), card expand and collapse (`AnimatedVisibility`) and arrow rotation (`animateFloatAsState`).
- **Light and dark previews** using one `@ThemePreviews` annotation.
- **Extension component:** `KitSearchBar`, a text field with a clear (X) button that appears only when there is text.

## Screenshots

| Light | Dark |
|---|---|
| ![Light mode](screenshots/light.png) | ![Dark mode](screenshots/dark.png) |

| Dynamic color | Card expanded |
|---|---|
| ![Dynamic color](screenshots/dynamic.png) | ![Card expanded](screenshots/expanded.png) |

## Project structure

```
app/src/main/java/com/example/componentkit/
├── MainActivity.kt                  Holds the dynamic-color switch state
└── ui/
    ├── theme/                       Color, Type, Shape, Theme
    ├── components/                  KitButton, KitTextField, StatusChip,
    │                                KitCard, KitSearchBar, ThemePreviews
    └── showcase/
        └── ComponentShowcaseScreen.kt   The only place that holds UI state
```

## Design rules

Every component follows three rules:

1. It takes `modifier: Modifier = Modifier` and applies it to its outermost element.
2. It never hard-codes colors, fonts or corner sizes. It reads them from `MaterialTheme`.
3. It is stateless. It receives values and reports changes through callbacks.

State lives in `ComponentShowcaseScreen` (with `rememberSaveable`, so it survives rotation) and in `MainActivity` for the dynamic-color switch.

## How to run

1. Clone the repository:
   ```
   git clone https://github.com/paowerz/ComponentKit.git
   ```
2. Open the folder in Android Studio and let Gradle sync finish.
3. Run it on an emulator or phone. Use Android 12+ to see dynamic color.

## Commit history

| Commit | Part |
|---|---|
| Part A & B | Custom theme and dynamic color |
| Part C | Reusable components |
| Part D | Animations |
| Part E | Showcase screen |
| Extension | KitSearchBar |