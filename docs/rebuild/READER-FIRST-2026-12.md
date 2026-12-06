# Veil Reader — reader-first rebuild, December 2026

## Scope and guardrails
Rebuild the Android product end to end on an isolated workstream. The running release and its data remain the control, not the test target. Redesign navigation, state ownership and the visual language from first principles; replace proven internals only when parity is demonstrated. No destructive migration, forced sign-in, production merge, Play publication or replacement of an installed app during this work. Start from main at 811f0d7d521fc11f110638a100c315f698d52fd5.

## Benchmark behaviors, not branding
- [Apple Books](https://support.apple.com/en-ca/guide/iphone/iphc1af7c57/ios): a clear current book, collections separate from reading controls, easy appearance changes.
- [Kindle](https://digprjsurvey.amazon.com/csad/help/node/TsdpGRrbNmNohmj2Q9?theme=light): visible filters, easy reset, and a distinction between unavailable content and content hidden by filters.
- [ReadEra](https://www.readera.org/): local files and offline use without registration. Match the convenience; do not claim parity for formats we have not tested.

## Audit snapshot, not device diagnosis
- LibraryScreen is ~4,000 lines, mixing navigation-adjacent saved state, retrieval, presentation, metadata and book information. Default Recent ranks by relevance while a query is entered. Series choice is limited to the decorative shelf preview. Collection can clear before async books arrive. These are source findings, not a claim about the user's installed binary.
- VeilApp owns book open/import, destructive confirmations, backup/restore, manga mutations and top-level UI. Establish separate screen state and explicit action boundaries incrementally; do not duplicate storage or renderer instances.
- ReaderScreen is ~6,800 lines. The durable locator, Readium/PDFium, existing canonical Paper and other distinct page modes are behavioral contracts, not redesign targets by default.
- Keep existing Room/Datastore identity and committed schema history. Treat file ownership, duplicate import, backup round-tripping, notes/highlights, and format-specific locators as release blockers. Manga/CBZ gets its own fixture and capability matrix.
- Drafts #557 and #558 contain proven retrieval improvements but also inherit unrelated reader extractions. #564 concerns the separate experimental Home flow; don't pull it into the existing shell without reproducing the race there.

## Target experience
Reading Now: one Continue action; no stats wall. Library: Import, search, explicit sorting, clear active filters, list/grid, collections and series; empty, loading, no results, errors and missing-file states are distinct. Reader: quiet chrome; settings reachable in one step. Castle, Path and other game features stay available off the primary reading journey. Compare two visual directions on real content: warm paper with deep ink (preferred baseline) and a restrained Grayfog variant. Choose on Persian/English readability, usable contrast and focus, not decorative novelty.

## Delivery sequence and gates
1. Baseline and protect: capture source SHA, app ID, existing behavior and sample EPUB/PDF/CBZ without personal data. Side-by-side Forge QA build; never uninstall or overwrite the user's reader.
2. Library first slice: independent series selection, explicit relevance vs. recent, saved filters and regression tests. Then make import/duplicates/retry and entry to Continue reliable before new discovery features.
3. New Reading Now + Library shell: converged navigation and one state owner per workflow; visually test both palettes with phone/tablet, 320/360dp, 100/150/200% text, RTL/LTR and TalkBack.
4. Reader and settings: adapt layout and controls, not proven rendering. Verify 50 turns, canceled gestures, each Paper/Paged/Slide/Scroll mode, orientation, location after process kill, annotations and offline.
5. Data and quality: restore representative older backups into a disposable library and compare counts, IDs, locators, settings and annotations; profile cold start, library with 1k/10k entries, search keystrokes and book open against the exact control build. Establish numerical budgets after measurements; reject regressions in primary actions.
6. Release candidate: exact SHA provenance, green CI, screenshots and end-to-end tests on physical Android, then user acceptance. Optional sync, gamification expansion and new integrations cannot block the core release.

## Exit checks for the first build
Import EPUB, PDF and image-rich CBZ in airplane mode; verify useful missing/broken-file messages; search with Persian keyboard variants; find series beyond first eight; compare Recent vs Relevance; mark favorite; open; return; force-stop and resume at the same location. Repeat with 200% font and TalkBack. Separate code checks, emulator evidence and real device evidence in reporting.
