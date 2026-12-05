# Android bug hunt parity and data clean-up, 5 December 2026

This brings the website in line with the Android work of 5 December 2026. Pushed to `main` for the Pages workflow. The release token is `20261205-v2-11` and the corpus dataset ID is `5feebbb3…`.

The Android commits (`f1b39f1`, `57b700f` and the icon commit) are local in `../Hadith-Pull-Android` and not pushed. Its [handoff](../../Hadith-Pull-Android/docs/HANDOFF-2026-12-05.md) lists every Android change.

## Search (`search-engine.js`)
- **One-word searches:** when the 300-candidate cut falls inside a tie, `spreadCut` spreads the places evenly over the tie instead of giving them to the lowest ids. "prayer" no longer returns only Bukhari. This is Android's `spreadCut`.
- **References:** `parseReference` needs the number to follow the collection name, with at most "hadith", "no" or "number" between. "a muslim who prays 5 times a day" is a plain search, not Muslim 5.
- **Arabic:** queries keep Arabic letter runs only, so "؟" or a Latin word no longer marks every result Closest.
- **Fixtures:** `tests/fixtures/android-search.json` was regenerated from the current Android sources. The oracle got `tools/oracle/PerfStub.kt` for Android's `perf.trace`. Gold found@1 went from 202 to 203 of 240; found@10 is unchanged.

## Data (synced from Android with `tools/sync-android.py`)
- **Hyphens:** 134 reviewed hyphen fixes in 118 narrations ("Mes- senger" to "Messenger", "she- camel" to "she-camel"). That gives a new dataset ID; URNs are unchanged. `search.db`, pools, grades, daily sayings and reading pools were rebuilt.
- **Narrator names:** 24 lose their printed vowel notes (`data/narrators/v1/index.json`).
- The Arabic text is unchanged.

## Caches (`sw.js`, `offline.js`)
- **Cache names:** the corpus cache is renamed `hadith-pull-data-5feebbb3`, and the shell and meta caches move to release `20261205-v2-11`. Every `?v=` in the pages moves with them.
- **Why:** corpus shards and `/data/` files are served cache-first. Under the old names, returning visitors would have kept the old text and search index.
- **Clean-up:** the worker deletes older corpus caches on activate. An offline copy needs one fresh download.

## Favicon
- **Change:** `favicon.svg`, `favicon-96x96.png`, `favicon.ico` and `apple-touch-icon.png` draw the logo at 74% of the canvas, centred, so its farthest pixel sits inside a circle.
- **Why:** Google's round search-result badge was cutting the leaf tip, which made the mark look zoomed.
- **Unchanged:** the header logo and the install icons.

## Logo files (`logos and favicons/`)
- **App logo:** `hadith-pull-logo_app.png` is redrawn from the clean SVG. The older drawing had a dent where the lower green curve meets the arrow; Android's app icons are redrawn the same way.
- **Profile pictures:** `profile-picture/` holds 2048 px pictures for YouTube and Instagram: cream, white and a transparent full logo. The logo is sized so a round crop keeps the whole mark.

## Release hashes
`data/parity-manifest.json` was rebuilt before the push. All 124 web tests pass.
