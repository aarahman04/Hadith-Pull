# Prompt: bring the 8 December Android changes to the website

Paste everything below the line into a new Claude Code session opened in `C:\Users\aarah\Hadith-Pull`.

---

Bring the website (`C:\Users\aarah\Hadith-Pull`) to parity with the Android app changes made on 8 December 2026. The Android repo is `C:\Users\aarah\Hadith-Pull-Android`. Read its commits from `dac7222` to the latest (`git log dac7222~1..HEAD`) and the 2026-12-08 entry in `docs/PROGRESS.md` there, for the exact behaviour. Read this repo's `CLAUDE.md`, `docs/ANDROID_WEB_PARITY.md` and the latest `docs/ANDROID-PARITY-*.md` first, and follow how earlier parity rounds were done.

Port these, checking first whether each one applies on the web (some Android bugs may not exist here; say so rather than inventing work):

1. **The Sunnah.com link says just "Sunnah.com"** (with its external-link icon), not "View on Sunnah.com", on the reference card. Arabic mode keeps its own label. Change only that card label: leave the privacy page and exported library files as they are. The link's text is the same size as the topics or chapter beside it (13 sp on Android, was 12). The grade pill is a step larger (text 11.5 to 12.5 sp, a little more padding, a larger dot); match the web pill's proportions to that.
2. **Topics in place of the chapter on the reference card** (owner ruling, 2026-12-08). The slot left of the Sunnah.com link shows the narration's topics, not the chapter:
   - Only topics that are on-screen category tiles, using their short (eyebrow) names, sorted by how few narrations the topic has (most specific first), no duplicate names.
   - One line only, kept short. Show 1 name, or 2 joined by " · " when the two together are 26 characters or fewer. Keep the 26 limit even though the link is shorter now (owner). The line must always show whole names, never cut off with dots; a test checks every narration's line fits in 26 characters.
   - Each name is a link (accent colour, medium weight) that opens that topic's page.
   - Fall back to the chapter (one line, ellipsis) when the narration has no shown topic, and always in Arabic mode.
   - Android code: `ui/topics/CategoryMap.kt` (`topicsByUrn`, `topicLine`, `TOPIC_LINE_CHARS`), `ui/components/ReferenceSummary.kt` (`TopicLineText`), tests in `app/src/test/.../ui/topics/TopicLineTest.kt`. Add an equivalent test in `tests/`.
3. **Narrator line names the Companion.** Under the narration, "Narrated by <Companion>" with the name as a link to that narrator's profile (the same profile the chain view opens). Narrations without a known Companion keep the old narrator text.
   - Data: `app/src/main/assets/science-of-hadith/companions.txt` in the Android repo, built by `tools/science-of-hadith/companions.py`. Format: first `p<TAB>person id<TAB>short name` lines, then `urn<TAB>person id` lines. Copy it byte for byte (data is shared byte for byte between the two sites); do not regenerate or edit names. The names have not been reviewed by the owner yet; do not change them.
   - Load it lazily, only when Read needs it.
4. **Search topic icons**: a topic result uses the icon of its own category tile (`iconOf(id)`), falling back to the category icon.
5. **Search/category index cached**: if the web rebuilds the category search index on every keystroke, build it once and reuse it.
6. **Export overwrite**: Android exports were appending to an existing file instead of replacing it. Check whether web export can do the same (likely not, since it downloads a new file); fix only if it can.
7. **Turned off or removed on Android, do not add to the web**: Reflect (private notes in the save sheet and under saved narrations) is off behind a flag. Remember (spaced recall) was tried and removed. If the web has Reflect, hide it the same way (behind a flag, code kept) and tell me.

Rules:
- Do not touch the typos listed in the Android `docs/data-fixes/typos-2026-12-08.md`; the owner left them.
- Rebuild `data/parity-manifest.json` before any push, or the Pages deploy is skipped.
- Verify each change in the browser preview (light and dark, phone and desktop width) and run the tests in `tests/`.
- Commit locally when done, with a new `docs/ANDROID-PARITY-2026-12-08.md` recording what was ported, what did not apply and why. Do not push until I say so.
