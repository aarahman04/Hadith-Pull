# Website header and favicon, 8 December 2026

## Browser tab and search result

The homepage advertises the square [96 px PNG favicon](../favicons/favicon-96x96.png) at a stable URL. The green letter and gold arrow use heavier strokes on an off-white circular badge. The letter keeps a narrow gap around the arrow, and the mark is centered with clearance from the rim. The ICO fallback includes 16, 32, and 48 px images. The Apple touch icon uses the same artwork.

The browser tab uses the new favicon as soon as it refreshes its cached icon. Google Search refreshes the result icon on its own crawl schedule. [Google Search favicon guidance](https://developers.google.com/search/docs/appearance/favicon-in-search)

## Header

Desktop uses the original 64 px header, 30 px logo tile, and original logo artwork. The mark inside the tile is 21.66 px, down from 24 px after two successive 5% reductions. Mobile keeps the 50 px header and uses the separate, padded [header mark](../favicons/header-mark.svg).

## Checks

- Checked mobile and desktop header dimensions and responsive image selection in Chromium, including both sides of the 720 px breakpoint.
- Compared favicon renders at tab sizes against light and dark backgrounds. Checked the centered mark stays inside the circle and both ICO files contain the same artwork.
- Passed 45 focused navigation, offline, and parity tests. Rebuilt the parity manifest and released the shell and metadata caches as `20261208-v2-14`.
