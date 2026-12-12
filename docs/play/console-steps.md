# What a person does in the Play Console

In order, once he decides to pay the US$25. Nothing here has been done yet.

## Before paying, have these ready

- A card for the one-time US$25 registration fee. Google takes cards only, not prepaid
  cards.
- A photo ID and proof of address matching the name he registers with.
- A real Android phone with the Play Store, for device verification and for testing the
  release later.
- The bundle: `KAYAN-2.2.aab` from the GitHub release `v2.2`.
- A NEW upload keystore (the pre-3.0 key was published in the repo and is
  compromised), referenced from gitignored `keystore.properties`, kept outside
  the repository. It becomes the upload key.

## 1. Create the developer account (about 30 minutes, mostly waiting)

1. Sign in to https://play.google.com/console with the Google account that should own the
   shop. Use one he will keep: moving an app between accounts is not supported.
2. Choose **personal** account type, pay the US$25, accept the Developer Distribution
   Agreement.
3. Complete identity verification: legal name, address, photo ID, and a selfie or document
   check if asked.
4. Verify the developer contact email and phone.
5. Set the **developer name** that will show publicly on the listing. This is separate from
   his legal name, which stays private.

## 2. Create the app (5 minutes)

1. Play Console > **All apps** > **Create app**.
2. App name: `KAYAN` (or `KAYAN · Everyday objects`).
3. Default language: English (United States).
4. App or game: **App**. Free or paid: **Free**.
5. Accept the developer program policies and the US export declaration.

## 3. Fill the store listing (30 minutes, copy is ready)

Grow users > Store presence > **Main store listing**:

1. Paste the app name, short description and full description from `listing.md`.
2. Upload the icon, the feature graphic and the six English screenshots from `graphics/`.
3. Contact details: email `karimalaraby96@gmail.com`, website
   `https://ecommerce-showcase-swart.vercel.app`. Leave the phone number empty unless he
   wants his mobile number public on the listing.
4. Add the Arabic listing: **Manage translations** > **Add** > Arabic, then paste the Arabic
   short and full description and upload `graphics/ar/`.

## 4. App content declarations (30 minutes)

Play Console > **App content**. Each of these must be green before a release can be
submitted.

1. **Privacy policy**: `https://ecommerce-showcase-swart.vercel.app/privacy.html`.
2. **Ads**: no ads.
3. **App access**: all functionality is available without special access. Browsing, the bag,
   checkout and order tracking work without an account.
4. **Content rating**: complete the IARC questionnaire. For this app every violence, sex,
   language, controlled-substance and gambling question is "no". It is a shop: no user
   interaction in the app, no user-generated content posted from the app, no location
   sharing. It will land at the lowest rating band.
5. **Target audience and content**: 18 and over. Not designed for children.
6. **News app**: no. **Government app**: no. **Health**: not a health app.
7. **Financial features**: no. There is no payment inside the app; orders are cash on
   delivery.
8. **Data safety**: answer exactly as `data-safety.md` lays out, including the account
   deletion questions and the web link
   `https://ecommerce-showcase-swart.vercel.app/delete-account.html`.

## 5. Testing tracks (this is the long part)

New personal developer accounts must run a closed test with at least 12 testers who stay
opted in for 14 days before production access is granted.

1. **Internal testing** > create a release > upload `KAYAN-2.2.aab`.
   - Enrol in Play App Signing when asked; upload key = your new keystore.
   - Paste the release notes from `listing.md`.
   - Add himself as an internal tester, install from the opt-in link on a real phone, and
     place one order to confirm the published build works.
2. **Closed testing** > create a release with the same bundle, add 12 testers by email,
   send them the opt-in link, and keep them opted in for 14 continuous days.
3. After 14 days, **Apply for production access**: answer the questions about the test, then
   roll out to production.

## 6. After it is live

- Every future update needs a higher `versionCode` and the same upload key. See `build.md`.
- Keep the listing's privacy policy and Data safety answers in step with the app: if a later
  version adds analytics, ads or a new permission, those forms have to change with it.

## What is already checked, so the console steps have nothing to prove

- The bundle is signed and its certificate matches the 2.1 release.
- `targetSdk` is 36, which Play requires for new apps since 31 August 2026.
- The privacy policy URL is public, returns 200, and reads as text even without JavaScript.
- Account deletion works inside the app and on the web, tested against the live API on
  12 December 2026.
