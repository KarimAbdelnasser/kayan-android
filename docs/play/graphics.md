# Graphics

Every file here was produced from the real app or from the shop's own artwork. No mockups,
no device frames, no text that is not part of the interface, no badges.

## Required by Play

| Asset | File | Exact size | Format | Notes |
| --- | --- | --- | --- | --- |
| App icon | `graphics/icon-512.png` | 512x512 | 32-bit PNG with alpha, 12.6 KB | Full-bleed ink tile with the shop's serif K, the same mark as the launcher icon. No rounded corners applied, no text, no badges. Play applies its own shape. |
| Feature graphic | `graphics/feature-graphic-1024x500.png` | 1024x500 | 24-bit PNG, no alpha, 164 KB | Cream panel with the wordmark, the shop's city and its one-line promise, then the headphones photograph on the right. Nothing important sits in the edge zones Play may crop. |
| Phone screenshots, English | `graphics/en/01-home.png` ... `06-wishlist.png` | 1080x1920 each | 24-bit PNG, no alpha, 95-895 KB each | Six, inside Play's limit of eight. 9:16, so they qualify for the large-format placements. |
| Phone screenshots, Arabic | `graphics/ar/01-home.png` ... `06-wishlist.png` | 1080x1920 each | 24-bit PNG, no alpha, 95-892 KB each | Same six screens with the app switched to Arabic, right-to-left layout. |

Play's rules these satisfy: PNG or JPEG, each side between 320 and 3840 px, longest side no
more than 2.3x the shortest (1080x1920 is 1.78), under 8 MB each, no alpha channel, no
device imagery, no calls to action, no ranking or price claims.

## How they were made

`app/src/test/java/app/kayan/store/PlayShotsTest.java` builds each screen through Robolectric
with the shop's fixtures, measures and lays it out at exactly 1080x1920, and writes the PNG.
Then `make_graphics.py` in the repository root converts them to 24-bit PNG without alpha and
composes the icon and the feature graphic from the bundled fonts (Fraunces, Inter) and the
shop's own product photograph.

```
gradle :app:testDebugUnitTest --tests "app.kayan.store.PlayShotsTest"
python3 make_graphics.py
```

## Alt text for the console

| Asset | Alt text (140 characters max) |
| --- | --- |
| Icon | The KAYAN monogram: a cream serif K on an ink-black tile. |
| Feature graphic | The KAYAN wordmark and "Everyday objects, chosen well" on cream, beside a photograph of over-ear headphones. |
| en/01-home | The KAYAN home screen: "Objects that earn their place", the shop button, and six department tiles. |
| en/02-shop | The shop screen with the search field, department filters and a grid of pieces with prices in EGP. |
| en/03-product | A product page: headphone photograph, thumbnail strip, quantity stepper and the add-to-bag bar showing EGP 2,910. |
| en/04-checkout | Checkout: the five delivery fields, the Beni Suef and Cairo delivery zones with their fees, a coupon field and the place-order bar. |
| en/05-order | Order tracking: the placed-to-delivered trail, the pieces with their amounts, the totals and the dated order history. |
| en/06-wishlist | The wishlist: four saved pieces with their prices and a filled heart on each. |
| ar/01-home | الشاشة الرئيسية: «حاجات تستاهل مكانها»، زر دخول المتجر، وستة أقسام. |
| ar/02-shop | شاشة المتجر: البحث، فلاتر الأقسام، وشبكة القطع بأسعارها بالجنيه. |
| ar/03-product | صفحة القطعة: صورة السماعة، الصور المصغرة، عدد القطع، وشريط الإضافة للشنطة. |
| ar/04-checkout | إتمام الطلب: بيانات التوصيل، مناطق بني سويف والقاهرة بمصاريفها، كود الخصم، وزر تأكيد الطلب. |
| ar/05-order | تتبع الطلب: مراحل الطلب من التسجيل للتسليم، القطع بمبالغها، والإجمالي وسجل الطلب بالتواريخ. |
| ar/06-wishlist | المفضلة: أربع قطع محفوظة بأسعارها. |

## Not supplied, and why

- **Tablet and Chromebook screenshots.** Play asks for at least four large-screen
  screenshots to show the app on tablets. The app is laid out at phone width and has no
  tablet-specific screen, so there is nothing honest to show there yet. The listing works
  today with the phone set alone.
- **Promo video.** Optional; none exists.
- **7-inch and 10-inch tablet graphics.** Same reason as above.
