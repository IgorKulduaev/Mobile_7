# Mobile_7 — Jetpack Compose recreation of a "90s style" store mockup

Three screens: Welcome, Catalog, Product.

## Rules

- The mockup is the single source of truth. Never drop or simplify an element that
  exists in the template: visual fidelity beats interactivity.
- Static layout only: no cart, favourites, filters, sorting or gallery switching.
  Screen switching is done with the two ‹ › arrow buttons in `Mobile7App.kt`;
  there is no bottom tab bar.
- Typography is Poppins only (`res/font/poppins_*.ttf`). It is injected through
  `LocalTextStyle` in `Theme.kt`, so never rely on the platform default font.
- Images are bundled in `res/drawable`. `cassette.png` is cut out (alpha) so it
  sits directly on the teal card; do not swap it for a photo with a background.

## Structure

- `app/src/main/java/com/example/mobile_7/ui/theme/` — screens, theme, colours
- namespace / applicationId: `com.example.jetpack2`
- Build: `./gradlew assembleDebug` (requires `local.properties` with `sdk.dir`)
