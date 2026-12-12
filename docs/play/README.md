# Google Play package for KAYAN

Everything needed to put KAYAN on Google Play, ready before the US$25 registration is
paid. Nothing here has been submitted to Google, and no Play account exists.

Version 3.0.0, versionCode 7, targetSdk 36 (the level Play requires for new apps from
31 August 2026).

## What is in this folder

| File | What it is |
| --- | --- |
| `build.md` | How the bundle is built and signed, the keystore, and the rules for future versions |
| `listing.md` | App name, short description, full description, category and contact details, in English and Arabic |
| `data-safety.md` | The Data safety form answers, each one traced to what the app actually does |
| `account-deletion.md` | The in-app deletion path and the public web link, with the test evidence |
| `graphics.md` | Every graphic, its exact size, where it came from and its alt text |
| `console-steps.md` | What a person does in the Play Console, in order, once the fee is paid |
| `graphics/icon-512.png` | 512x512 app icon |
| `graphics/feature-graphic-1024x500.png` | 1024x500 feature graphic |
| `graphics/en/*.png` | Six phone screenshots for the English listing, 1080x1920 |
| `graphics/ar/*.png` | Six phone screenshots for the Arabic listing, 1080x1920 |
| `graphics/evidence/account-delete-confirm.png` | The in-app deletion confirmation, kept as evidence for the Data safety answers |

The signed files themselves are attached to the GitHub release `v2.2`
(`KAYAN-2.2.apk` and `KAYAN-2.2.aab`); they are not committed to the repository.

## The app in one paragraph

KAYAN is a native Android storefront for the shop at
https://ecommerce-showcase-swart.vercel.app. It is written in Java against the Android
framework UI toolkit, with no WebView and no third-party runtime libraries. It shows the
shop's thirty-two pieces across six departments, with variants and their own stock,
delivery zones with their own fees, coupons, a bag, cash-on-delivery checkout, order
tracking with the full status history, ratings and reviews, a wishlist, and an account
with saved addresses and order history. Arabic and English, with true right-to-left
layout. Orders placed in the app are real orders in the shop's counter, with stock
decremented and the status timeline shared with the website.

## What is still open

- The US$25 registration fee has not been paid, by design. No Play account exists.
- The store listing text in `listing.md` needs his approval before it is pasted in.
- Only phone screenshots are supplied. The app has no tablet-specific layout, so a
  large-screen listing would need four more screenshots rendered at tablet sizes; the
  console accepts a phone-only listing today.
- The public contact phone on the listing is left empty; the shop's email and website are
  filled in. Publishing his mobile number there is his call.
