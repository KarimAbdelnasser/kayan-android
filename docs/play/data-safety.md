# Data safety

Play Console > App content > Data safety. Every answer below is what the app does, checked
against the code in `app/src/main` rather than copied from a template.

## What the app actually does

- It talks to one server: `https://ecommerce-showcase-swart.vercel.app`, over HTTPS. The
  base URL is the only host in the app (`Api.java`, `BASE`). There is no cleartext traffic:
  the manifest sets no `usesCleartextTraffic`, and targetSdk is 36, so Android blocks plain
  HTTP by default.
- It asks for two permissions, both normal and both for the shop itself:
  `android.permission.INTERNET` and `android.permission.ACCESS_NETWORK_STATE`.
- It has no advertising SDK, no analytics SDK, no crash reporter, no social login and no
  third-party runtime library at all. The only dependencies in `app/build.gradle` are
  `junit` and `robolectric`, both test-only.
- It reads no location, contacts, photos, files, microphone, camera, calendar or device
  identifiers, and it never asks for them.
- On the device it keeps, in the app's private preferences: the chosen language, the
  account session token, the account's name and email for display, the bag, the wishlist
  and the last order number. Signing out removes the token, name and email; deleting the
  account removes the token and the wishlist as well.
- There is no card payment anywhere: orders are cash on delivery, and the app never asks
  for a card number.

## Section 1: Data collection and security

| Question | Answer |
| --- | --- |
| Does your app collect or share any of the required user data types? | **Yes** |
| Is all of the user data collected by your app encrypted in transit? | **Yes** (HTTPS only) |
| Do you provide a way for users to request that their data is deleted? | **Yes** |

## Section 2: Data types

For every row: collected = Yes, shared = No, processed ephemerally = No. "Shared" is No
because nothing leaves the shop: the server and database are the developer's own hosting,
acting on his behalf, which Play counts as a service provider, not a third party.

| Category | Data type | Collected | Required or optional | Purpose |
| --- | --- | --- | --- | --- |
| Personal info | Name | Yes | Required | App functionality, Account management |
| Personal info | Email address | Yes | Required | App functionality, Account management |
| Personal info | Phone number | Yes | Required | App functionality (the courier calls it) |
| Personal info | Address | Yes | Required | App functionality (delivery) |
| Financial info | Purchase history | Yes | Required | App functionality (orders, tracking, order history) |
| App activity | Other app activity | Yes | Optional | App functionality (the wishlist) |

Everything else in the form stays unchecked: location, health, messages, photos, videos,
audio, files, contacts, calendar, web browsing, in-app search history, installed apps,
crash logs, diagnostics, device or other IDs, advertising ID.

Two notes a reviewer could ask about:

- **Why is the wishlist declared?** It is saved both on the device and, when signed in, on
  the account, so it is user data held on the server.
- **Why is nothing marked optional except the wishlist?** Name, email, phone and address
  are needed to place any order, guest or signed in. The account itself is optional: the
  shop can be browsed and an order placed without one.

## Section 3: Data deletion

| Question | Answer |
| --- | --- |
| Does your app allow users to create an account? | **Yes** |
| Does your app provide a way for users to delete their account and data in-app? | **Yes** |
| Web link for account deletion | `https://ecommerce-showcase-swart.vercel.app/delete-account.html` |
| Data types deleted when an account is deleted | Name, email address, phone number, address, purchase history's personal details, other app activity (wishlist) |
| Is any data retained? | **Yes**, explained below |

What is deleted: the account row (name, email, hashed password), the saved addresses, the
wishlist, and the name, email, phone and address attached to past orders. What is kept: the
order itself (order number, items, amounts, status history), because the shop has to keep
sales records; it stays with the personal details removed. The same text is on the public
deletion page and in the privacy policy, so the three do not disagree.

## Section 4: Other App content answers that touch data

| Question | Answer |
| --- | --- |
| Does your app contain ads? | **No** |
| Does your app provide financial features? | **No** (cash on delivery; no payments, lending or wallets in the app) |
| Is your app a news app? | **No** |
| Is your app a government app? | **No** |
| Is your app designed for children? | **No**; target audience 18+ (shopping) |
| App access: is any part of the app restricted? | **No.** Browsing, the bag, checkout and order tracking all work without an account, so a reviewer needs no credentials. |
| Health apps declaration | Not a health app |
| Independent security review | **No** |

## Evidence behind the answers

- `app/src/main/AndroidManifest.xml`: the two permissions, and the eight activities, no
  services, no providers, no receivers.
- `app/src/main/java/app/kayan/store/Api.java`: the single HTTPS base URL and every call the
  app makes (`/product/search`, `/product/:id`, `/product/:id/reviews`, `/shipping/zones`,
  `/coupons/check`, `/checkout`, `/track`, `/account/*`, `DELETE /account`).
- `app/src/main/java/app/kayan/store/Store.java`: exactly what is kept on the device.
- `app/src/main/java/app/kayan/store/AccountActivity.java`: the Delete account path.
- `docs/play/account-deletion.md`: the live test of that path.
