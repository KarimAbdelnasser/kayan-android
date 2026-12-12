# KAYAN - Android storefront

A native Android app for **KAYAN**, a small storefront of thirty-two objects across six
departments. It is the phone companion to https://ecommerce-showcase-swart.vercel.app and
talks to the same public API.

Orders placed here are real orders on the store: they land in the merchant counter, the
stock on the shelf goes down, and the shop confirms each one by phone before dispatch.
Payment is cash on delivery.

Stack: native Android in Java against the framework UI toolkit (no React Native, no
WebView, no third-party UI libraries), Gradle, minSdk 24, targetSdk 36, compileSdk 36.
Product photography and fonts are bundled in the APK so the shelf renders offline.

## What is in it

- Departments home with the week's shelf
- Shop with live search and department filters
- Product page with gallery, variants and their own stock, reviews and related pieces
- Bag with quantities and totals, one line per variant
- Checkout with delivery zones (fee and free-over threshold), coupon codes and a live total
- Order tracking with the full status history and the money split
- Ratings and reviews on every piece
- Checkout with the same five fields the site collects
- Order confirmation and order tracking with a status trail
- Account: sign in, create account, my orders, saved addresses, delete account
- Wishlist, kept on the device and mirrored to the account when signed in
- Arabic and English with true right-to-left layout, Egyptian Arabic copy, EGP prices

No WebView anywhere: every screen is an Android view hierarchy built in Java against the
framework UI toolkit, with hand-drawn vector icons and the site's own typography (Fraunces
and Inter for English, Amiri and IBM Plex Sans Arabic for Arabic).

## Screens

Home (departments and the week's shelf) - Shop (search, department filters) - Product
(gallery, stock, quantity, related) - Bag - Checkout - Order confirmation and tracking -
Account (sign in, register, my orders, addresses) - Wishlist.

## Build

Requires JDK 17, Gradle 8.11.1 and the Android SDK (platform android-36, build-tools 36.0.0).
Android Gradle Plugin 8.9.3, which is the first that supports compileSdk 36.

    gradle :app:testDebugUnitTest      # renders every screen to app/build/shots/*.png
    gradle :app:assembleRelease        # app/build/outputs/apk/release/app-release.apk
    gradle :app:bundleRelease          # app/build/outputs/bundle/release/app-release.aab

`ShotsTest` renders all screens at phone size (1080x2340) in both languages and writes PNGs,
so UI changes are checked by looking at pixels rather than trusting the layout code.
`PlayShotsTest` renders the same shop at 1080x1920 (the 9:16 size Google Play asks for) for
the store listing, plus a shot of the account deletion confirmation. `python3 make_graphics.py`
turns those into the Play graphics under `docs/play/graphics/`.

## API

The same endpoints the website uses: `/product/search`, `/product/:id`, `/checkout`,
`/track/:id`, `/track?order=&email=`, `/account/login`, `/account/register`, `/account/me`,
`/account/orders`, `/account/addresses`, `/account/wishlist`. Account calls carry the
`x-auth-token` header.

## Release

    gradle :app:assembleRelease
    gradle :app:bundleRelease

Version 2.3 ships both: `KAYAN-2.3.apk` for installing by hand and `KAYAN-2.3.aab` for
Google Play, which only accepts bundles for new apps. The 2.2 files are attached to the
GitHub release `v2.2`; 2.3 is `versionCode 6`. Attach future builds the same way; the personal token used to publish this repo has
no `workflow` scope, so the workflow file is not in the tree.

## Google Play

`docs/play/` holds the whole submission package: the store listing text in English and
Arabic, the Data safety answers traced to the code, the account deletion paths with their
test evidence, every graphic at the size Play requires, how the bundle is built and signed,
and the order of steps in the Play Console once the registration fee is paid. Start at
`docs/play/README.md`.

## Licence

MIT, see LICENSE. The KAYAN name, copy and product photography belong to the store.

## Signing

Release builds read their signing details from `keystore.properties` at the repo root. That
file is gitignored and must never be committed; `keystore.properties.example` shows its four
keys. The upload keystore itself is kept outside this repository.

- certificate: `CN=Karim Alaraby, OU=KAYAN, O=KAYAN, L=Beni Suef, ST=Beni Suef, C=EG`
- certificate SHA-256: `fb5e93bfcd5a9c5292c895eb2fa734588b1eda117b836ffe53b053dd79df5447`
- valid until 2054

This key is the app's identity on Google Play. With Play App Signing, which is mandatory
for new apps uploaded as a bundle, it is the upload key: Google keeps the signing key and
re-signs for devices, but it still identifies who may upload, and an update signed with a
different key is rejected. Keep the keystore and its password somewhere safe outside
this repository: if it is lost, the listing can never be updated again without a key reset.
