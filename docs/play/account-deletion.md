# Account deletion

Play requires two paths for an app that lets people create an account: one inside the app,
and one public web page. KAYAN has both, and both call the same endpoint, so they cannot
drift apart.

## In the app

Account (bottom tab) > signed in > scroll past My orders and Addresses > **Delete account**.

The button opens a two-step confirmation: a warning that it cannot be undone, then
**Yes, delete** or **Keep account**. Confirming calls `DELETE /account` with the account's
session token, clears the token and the wishlist from the device, and returns to the signed
out account screen with the message that the account was deleted and past orders stay with
the details removed.

Code: `AccountActivity.java` (`signedIn()`, the "Delete account" block) and
`Api.deleteAccount()` in `Api.java`.

Screenshot: `graphics/evidence/account-delete-confirm.png` (1080x1920), rendered from the
real activity by `app/src/test/java/app/kayan/store/PlayShotsTest.java`
(`deletionConfirm`), not mocked up.

## On the web

`https://ecommerce-showcase-swart.vercel.app/delete-account.html` (public, no sign-in
needed). Signed in, the account page deletes immediately; without signing in, the page takes
a deletion request with an email. The page is linked in the footer of every page of the shop
and from the privacy policy.

## What the server does

`DELETE /account` (in `api/index.ts` of the website repository):

1. Deletes the delivery details attached to the customer's past orders.
2. Detaches the orders from the account (`userId` set to null) and keeps them as sales
   records.
3. Deletes the saved addresses.
4. Deletes the wishlist rows.
5. Deletes the account row itself.

The response is `{"deleted":true,"accountRemoved":true,"ordersKept":<n>}`.

## Live test, 12 December 2026

Run against the production API, on a throwaway account, exercising the same call the app
makes:

```
POST /account/register            -> 200, token issued
GET  /account/me   (with token)   -> 200
DELETE /account    (with token)   -> {"deleted":true,"accountRemoved":true,"ordersKept":0}
GET  /account/me   (same token)   -> 401
POST /account/login (same email)  -> 401
```

So the account is gone, the token stops working, and the email can no longer sign in.

## Related fix made at the same time

A tracking link with a malformed order id used to answer **500** (`invalid input syntax for
type uuid`), because Postgres rejected the id before the lookup could say "not found". It
now answers 404 for a malformed id, and 404 for a well-formed id that does not exist.
`/media/:id` and the two `/account/orders/:id` routes got the same guard. The live site was
redeployed and re-checked: no endpoint returns 500 for a bad id.
