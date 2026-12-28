# Bug Evidence Pack — Social Hike (Build 2)

Re-tested live on **28 Dec 2026**, Android, logged in as **Ananta**, Instagram **@ibytetest01** connected to Studio.
Each bug below has a screenshot in this folder + simple steps to reproduce.

> Status key: 🔴 still happens · 🟢 now fixed/changed · ⚪ not re-captured this round (see note)

---

## 🔴 B2-10 — Photo upload messages don't match (only JPG really works)
**Screenshots:** `B2-10a_webp-rejected-toast.png`, `B2-10b_png-blocked-banner.png`

**Steps:**
1. Studio → **New post** → tap **Add a photo (optional)**.
2. Pick a **WEBP** (or BMP/GIF) image → black toast says **"Choose a JPG or PNG photo."** (screenshot 10a) — this tells the user PNG is OK.
3. Tap **Add a photo** again → pick a **PNG** image → it loads, but a yellow banner says **"Instagram can't take this photo — Instagram only takes JPG photos. This one is a PNG."** and **Generate is disabled** (screenshot 10b).

**Problem:** step 2 says "JPG or PNG", step 3 says "JPG only". They contradict. In reality **only JPG posts.**
**Fix idea:** one message everywhere ("JPG only"), or auto-convert PNG/WEBP to JPG.

---

## 🔴 B2-11 — Photo picker shows photos the app will reject
**Screenshot:** `B2-11_picker-all-formats.png`

**Steps:**
1. Studio → New post → **Add a photo**.
2. The gallery shows **JPG, PNG, GIF, BMP, WEBP** — all selectable.
3. Pick any non-JPG → app rejects it (see B2-10).

**Problem:** the picker lets you choose 5 formats, but 4 get refused afterwards.
**Fix idea:** open the picker filtered to **JPG only** so wrong formats can't be chosen.

---

## 🔴 B2-09 — Post pictures are blank in the Comments list
**Screenshot:** `B2-09_comments-blank-thumbnails.png`

**Steps:**
1. Studio → **Comments** → "Choose a post".
2. Look at the list — most posts show a **blank grey image box** instead of the post photo (even the mountain-lake post that definitely has an image). Only a couple of rows load the real picture.
3. Open any blank-thumbnail post → the picture **does** load on the detail screen.

**Problem:** the small thumbnails in the list don't load. **Fix idea:** fix the list image loader.

---

## 🔴 B2-06 — Editing a package doesn't show the saved price
**Screenshot:** `B2-06_addpackage-rate-empty.png`

**Steps:**
1. Home → **Add package**.
2. The **Video** format says "**Already added**", but the **"Your rate" box is empty** (just ₹) and the footer says "**0 packages filled**" — even though a ₹599 YouTube Video offer already exists.

**Problem:** the existing price isn't loaded into the form for editing. **Fix idea:** prefill the saved rate.

---

## 🟢 B2-03 — "Connected" vs "Can't post yet" — now mostly FIXED
**Screenshots:** `B2-03a_channels-instagram-connected.png`, `B2-03b_studio-instagram-ready.png`

**What changed:** Earlier, Channels said "Connected" while Studio said "Can't post yet" (confusing). Now that posting is enabled, Channels says **"Connected"** (10a) and Studio says **"Ready — Posts and comments are on"** (10b). The confusing part is gone.
**Minor leftover:** the two screens still use **different words** ("Connected" vs "Ready"). Small polish only.

---

## ⚪ Other bugs (documented, not re-screenshotted this round)
These are in the main report (`docs/Build2-Report.md` §7) with steps. No new screenshot because they can't be re-triggered cleanly now:

- **B2-01** — Instagram login opens the external Chrome browser (Instagram already connected, can't re-trigger). Earlier evidence: `13-build2-newfeatures/04`.
- **B2-02** — Profile (last) bottom-tab is hard to tap; only a center tap works. (Behavior, not a single screenshot.)
- **B2-04** — App version never changes (still 1.0.0 / build 1). Evidence is from the APK, not a screen.
- **B2-12** — "Next post" card on Studio home stays stale after a scheduled post fires (needs another scheduled post to show). Earlier evidence in `16-build2-schedule-and-formats/`.
