# Social Hike — New Build (Build 2) Test Report

**Source:** loadly.io build → `socialhike_1.0.0.apk` (71 MB) · **Package:** `com.socialhike.app`
**Version:** versionName **1.0.0**, versionCode **1** (⚠️ unchanged from the previous build — see D4)
**Tested:** Android emulator (Medium_Phone, 1080×2400) · Influencer account **demo01@yopmail.com ("Ananta")** · 2026-12-24
**Backend seen during OAuth:** `socialhike.vercel.app` · Evidence: `docs/test-evidence/13-build2-newfeatures/`

---

## 1. What changed (create → login → after login)

### New feature: **Social Studio** (the headline addition)
A dedicated **"Studio"** tab in the bottom nav. Purpose (per the app): *"Describe a post and AI makes the image and caption. Approve it, and it goes to Instagram and Facebook. You can reply to comments and hide bad ones too."*
Consent screen grants: ✓ Publish approved posts · ✓ Show comments + send replies · ✓ Hide/unhide comments · ✗ never post unapproved · ✗ never delete a comment. Access removable in **Channels**.

### Other new / changed items
| # | Change |
|---|---|
| C1 | **Bottom nav redesigned:** Home · Explore · **Studio** · **profile avatar** (was Home/Explore/You) |
| C2 | **Global search** on Home ("Search brands, deals, chats") |
| C3 | Home quick actions: **Add package · Channels · Find brands · All deals** |
| C4 | **Channels** ("Your platforms") — connect YouTube / Instagram / Facebook for verification; "coming soon": X, Snapchat, LinkedIn, Twitch, Moj, ShareChat, Josh |
| C5 | **"Finish your profile"** progress tracker ("2 to go" ring + checklist: connect a social account, add a service) — addresses old incomplete-profile gap (#18) |
| C6 | **Earnings & payouts** card on Home |
| C7 | **"Pitch this brand"** on a brand's profile — influencers can now proactively pitch brands (new reverse outreach) |
| C8 | Explore is now **"Discover brands"** — 2-column grid of brand cards |
| C9 | Notification bell with unread **badge (6)** |
| C10 | **Android splash is now fully branded** (dark, wordmark + tagline + spinner) — **fixes old #34** (Android previously had a bare white splash) |
| C11 | Login **"Hello" heading letter-spacing fixed** — fixes old UI-5 |
| C12 | Deal states incl. **"Declined"**; chat-based deals ("QA collab test — chat check") |

---

## 2. Defects found (Build 2)

| ID | Sev | Defect | Evidence |
|---|---|---|---|
| **B2-1** | 🟠 | **Studio Instagram OAuth launches the EXTERNAL Chrome browser** (not an in-app Custom Tab). On a fresh device Chrome's own onboarding ("Make Chrome your own") blocks the flow; the user is thrown out of the app and the redirect-back is fragile. | 04 |
| **B2-2** | 🟠 | **Profile / avatar bottom-nav tab has a small / misaligned hit target** (re-assessed after full sweep). It *does* open — but only when the tap lands near the centre of the avatar icon (~x900,y2250). Taps slightly higher (y≈2235) or toward the right edge (x≈1017) **fall through to the card behind the nav bar** and don't switch tabs. Home/Explore/Studio open from anywhere in their cell. Fix: enlarge the avatar tab's touch target to match the others. | 10 |
| **B2-3** | 🟢 | **Mostly FIXED (re-test 28 Dec).** Originally: Instagram said **"Connected"** in Channels but **"Can't post yet"** in Studio. After posting was enabled, Studio now shows **"Ready — Posts and comments are on"** and Channels shows **"Connected"** — the confusing/alarming part is gone. **Only leftover:** the two screens still use different words ("Connected" vs "Ready") — minor polish. | 17/B2-03a,b |
| **B2-4** | 🟠 | **Version not bumped:** a clearly different build still reports versionName **1.0.0 / versionCode 1**. Makes QA/update tracking and crash triage impossible. | (aapt) |
| **B2-6** | 🟡 | **"Add package" edit-prefill gap:** the Video format shows **"Already added"** but the rate field is **empty** and the counter reads "0 packages filled", even though an active **₹599 YouTube Video** offer exists (visible in Home → Your packages and Profile → Offers). The existing rate isn't loaded into the form. | 04 |
| **B2-7** | 🟢 | **Copy nit:** brand "About" auto-text reads *"…is a gaming brand based in an **unspecified city**."* — awkward filler; omit the location clause when unknown. | 06 |
| **B2-8** | 🟢 | **Data hygiene:** obvious **test brands** are live in the Discover-brands catalog (Abcd, Abc, Qa) and some seed brands use unrelated stock covers (e.g. a **horse-in-snow photo for "Vexnora Gaming"**). Seed/demo-data quality, not a rendering bug. | 06 |
| **B2-10** | 🟠 | **Photo-upload format messages contradict each other (only JPG actually works).** See §6 for the full matrix. Reject toast for WEBP/BMP/GIF says *"Choose a JPG **or PNG** photo"*, but choosing a **PNG** then shows *"Instagram only takes JPG… this one is a PNG"* and blocks posting. Net: PNG is advertised as OK in one place and refused in another; only JPG posts. | 16/09-11 |
| **B2-11** | 🟡 | **Photo picker is not pre-filtered, so users can pick formats the app will refuse.** The system photo picker is opened with a broad `image/*` filter, so JPG, PNG, GIF, BMP and WEBP all appear and are selectable — then 4 of those 5 are rejected after selection. Picker should request only the accepted type(s) (`image/jpeg`) so bad formats can't be chosen. | 16/08 |
| **B2-12** | 🟡 | **Studio home "Next post" card is stale after a scheduled post fires.** After the 4:10 PM post auto-published (moved to Posts → Posted), the Studio home still showed a *"Next post — Today, 4:10 PM"* card for the already-published post. It only clears on a fresh load. Cosmetic/state-refresh, no data loss. | 16/06 vs ap01 |

> **Note on old B2-5 (placeholder images):** re-assessed and **downgraded**. The profile avatar/cover (app-screenshot + Rolls-Royce) are **user-uploaded by the demo01 account**, i.e. test data, not an app bug. The only app-side part is seed brand imagery — now tracked under **B2-8**.

### Fixed since last build ✅
- **#34** Android splash now branded (matches iOS). · **UI-5** "Hello" heading spacing normal. · **#18**-style gap now has a "Finish your profile" tracker.

---

## 3. Social Studio deep-test — ✅ DONE

The Studio gate (Instagram/Meta OAuth) was passed **by a human** (the user completed the reCAPTCHA + Meta consent — I did not solve the CAPTCHA, as noted below). Instagram account **@ibytetest01** connected. I then deep-tested every Studio feature. Evidence: `docs/test-evidence/15-build2-studio/`. **No crashes.**

> Note: the earlier gate showed `@ananta_kp`; the user ultimately connected `@ibytetest01`. Not a bug — just a different test account.

| Feature | Test | Result |
|---------|------|--------|
| **New post (AI)** | Typed a QA prompt → **Generate post** | ✅ AI produced an **accurate image** (minimal desk, MacBook, coffee, morning light) **+ caption** ("QA test post. ☕💻"), with live "Caption / Image being made" progress. Quota shown ("10 AI images left today"). |
| **AI-content label** | — | ✅ Image carries an **"AI-generated" watermark** (good transparency/compliance). |
| **Regenerate / edit** | New image, New caption, Edit with AI | ✅ present |
| **Save / Delete draft** | — | ✅ Delete asks to confirm ("can't undo this") |
| **Check & approve** | — | ✅ **Approve button is disabled until "I've checked the image and caption" is ticked** — enforces the consent promise ("never post unapproved"). |
| **Schedule** | Pick date (Dec 30) + time (6:30 PM IST) → scheduled | ✅ Date/time picker (past dates disabled, 30-day cap, timezone shown); post entered **Scheduled** with Change time / Edit post / Cancel. "Posts by itself… even when the app is closed." |
| **Cancel schedule** | — | ✅ Cancelled cleanly → "post is in your drafts", **Scheduled 0** (nothing auto-posts). |
| **Scheduled auto-post (end-to-end, live)** | Generated a new AI post, scheduled it for **Today 4:10 PM IST** (~12 min out), left it, waited past the time | ✅ **FULL PASS.** At 4:10 PM the post **auto-published with no app interaction**: it moved Scheduled → **Posted** (tabs: Scheduled 0 / All 1), and the post now appears in **Comments** with source **"Instagram, Thu 24 Dec, 4:10 PM"** — i.e. it genuinely landed on the live Instagram (@ibytetest01), confirming server-side scheduling works. Evidence `16/01–07`. (One cosmetic issue: Studio-home "Next post" card stayed stale — **B2-12**.) |
| **Posts list** | All / To approve / Scheduled / Needs… + calendar + "+" | ✅ |
| **Comments** | "Choose a post" → opens a post | ✅ pulls the connected IG's real posts; per-post view + open-in-IG link |
| **Auto-hide comments** | Hide-bad-comments toggle, **Blocked words** (add + always-on starter list, catches obfuscation like `f@ke`), Check-with-AI toggle, Hidden-comments list, Check-now | ✅ all present with clear safety copy ("Nothing is deleted", "Honest criticism stays") |

**New defect found during Studio testing**

| ID | Sev | Issue | Evidence |
|----|-----|-------|----------|
| **B2-9** | 🟡 | **Post thumbnails are blank in the Comments → "Choose a post" list** — every row shows a generic image-placeholder icon instead of the post's picture. The same images **do load** in the post-detail header, so it's a list-thumbnail loading/rendering bug, not missing data. | 08 |

**Could NOT be tested (data limitation, not a bug): reply / hide / unhide a real comment.** I went through the connected IG account's posts **one by one** (8+ posts incl. all with real captions) — **every one shows "No comments yet."** These posts were created via API and carry zero comments, so there is no live comment to reply to or hide. Also note: **the Studio app can only *moderate* comments (read / reply / hide) — it cannot *create* one**, so a comment can't be generated from inside the app; it must come from a real Instagram account commenting on the post in Instagram. **To finish this test:** have any IG account leave one comment on any of these posts, then reply / hide / unhide can be exercised immediately.

**Not done on purpose: live publish.** I did **not** use "Post now → Approve and post now" — that posts to the real public Instagram. Say the word and I'll publish one test post (or you can), which also lets us verify it lands in "Posted".

**CAPTCHA note (why the human step was needed):** the Meta login threw a Google reCAPTCHA "I'm not a robot" check. I don't solve CAPTCHAs from an automated session (it would be a bot-detection bypass), so the user passed it. After that, the whole Studio feature set was testable as above.

---

## 4. Full functional sweep — every reachable screen (Android)

Evidence: `docs/test-evidence/14-build2-functional-sweep/`. **No crashes or hangs anywhere.**

| # | Area | What was exercised | Result |
|---|------|--------------------|--------|
| 1 | **Home** | Search, 4 quick actions, Earnings card, Social Studio card, Recent deals, Creator tips (expand/collapse), Your packages | ✅ all work |
| 2 | **Notifications** | Filter tabs (All 8 / Unread 6 / Orders / Messages / Payments), Today/Earlier grouping, Mark all read, **tap a notification → deep-links to the right screen** | ✅; badge "6" = Unread count (consistent) |
| 3 | **Deal + chat thread** | Deal card (₹1,000, Due date), progress (Closed/declined), product + tags, chat with **read receipts (✓✓)**, "…" menu → Deal details / Block / Report | ✅ |
| 4 | **Add package** | Rate input (₹), quantity, delivery dropdown, Price-on-request / Negotiable toggles, **live "N packages filled" counter** | ✅ (see B2-6 prefill gap) |
| 5 | **Channels** | YouTube & Instagram "Connected", Facebook Connect + **"?" setup-help sheet**, legal links, coming-soon platforms | ✅ (see B2-3) |
| 6 | **Explore / Discover brands** | Category chips, **live text search** ("Amazon" → Amazon.in only), **Filters sheet** (Account type / City / Category / Verified-only), apply + **Clear filters**, empty state "No matches" | ✅ |
| 7 | **Brand profile** | About, categories, **"Pitch this brand"** CTA | ✅ |
| 8 | **Pitch a collaboration** (new) | Title, product, brief (0/4000), platform & usage dropdowns, deadline, price — **empty-submit validation** fires: *"Enter a title, product, brief and a positive total price."* | ✅ |
| 9 | **My deals** | Filter tabs All / Negotiating / Accepted / Closed, **correct categorization** (Declined → Closed 1), clean empty state "No deals here yet" | ✅ |
| 10 | **Earnings & payouts** | Net-earnings tiles, "Setup required", **Payout details** KYC form (name/PAN/GST/bank/IFSC/UPI, masked field + eye toggle) with **per-field inline validation**, empty transaction state | ✅ |
| 11 | **Profile** | Portfolio / Offers 1 / Platforms 2 tabs, **Edit profile** (cover/avatar/headline/location/link/prefs), **View as brand**, **Media kit** (+ PDF export), stats | ✅ (tab-open caveat = B2-2) |
| 12 | **Account menu** (gear) | Earnings, Subscription, Notifications, Settings, FAQs, Sign out | ✅ |
| 13 | **Subscription** | Active/Public, Monthly ₹300 (AutoPay On, next charge 24 Jan 2027), plan switch (6-mo / Yearly), **savings math correct** (44% / 58%), **Cancel AutoPay** with clear messaging | ✅ |

**Strengths observed:** notification deep-linking, read receipts, consistent badge counts, solid form validation (pitch / payout / package) with clear inline errors, correct deal categorization, clean empty states throughout, correct subscription pricing math, Media-kit PDF export, live search/filter.

## 5. Still not covered
Studio is now tested (§3) and the **scheduled auto-post is verified end-to-end** (fires server-side, lands on live Instagram). Remaining gaps: **comment reply / hide / unhide** (no comments exist on the connected IG account — needs a real comment first; see §3). Also not exercised to avoid state changes: Facebook OAuth, actually sending a pitch, committing a plan switch / Cancel AutoPay, saving payout KYC, Sign out, PDF share. (Immediate "Post now" was not separately run because the scheduled path already proved a live publish to Instagram.)

---

## 6. Photo-format test — "Add a photo (optional)" in New post

**Method:** generated labelled test images in 7 formats, pushed them to the device gallery, and selected each in New post → *Add a photo*. Evidence: `docs/test-evidence/16-build2-schedule-and-formats/08–12`.

| Format | Appears in picker? | On selection | Net result |
|--------|--------------------|--------------|------------|
| **JPG** | ✅ | Loads as "Your photo · Posted as it is", **no warning** | ✅ **Accepted & postable** |
| **PNG** | ✅ | Loads into slot, **but yellow banner**: *"Instagram can't take this photo — Instagram only takes JPG… This one is a PNG."* → Instagram target blocked, Generate disabled while IG is on | ⚠️ **Accepted into UI but not postable to Instagram** |
| **WEBP** | ✅ | Rejected instantly — toast *"Choose a JPG or PNG photo."* (never loads) | ❌ Rejected |
| **BMP** | ✅ | Rejected instantly — same toast | ❌ Rejected |
| **GIF** | ✅ | Rejected instantly — same toast | ❌ Rejected |
| **TIFF** | ❌ not shown | — | ❌ Can't be chosen (OS picker hides it) |
| **SVG** | ❌ not shown | — | ❌ Can't be chosen (OS picker hides it) |

**Conclusion:** **only JPG is actually usable** for an Instagram post. The format handling is spread across three different, partly-contradictory messages (reject toast says "JPG or PNG"; PNG banner says "JPG only"; picker offers 5 formats). See **B2-10** (contradiction) and **B2-11** (picker not pre-filtered).

---

## 7. Bugs as clear reproduction steps (for the dev)

> Device: Android, Social Hike `com.socialhike.app` 1.0.0, Influencer account with Instagram **@ibytetest01** connected to Studio.

### B2-10 — Photo format messages contradict each other (🟠)
1. Studio → **New post**.
2. Tap **Add a photo (optional)**.
3. Pick a **WEBP** (or BMP/GIF) image → toast appears: **"Choose a JPG or PNG photo."** → *implies PNG is acceptable.*
4. Tap **Add a photo** again, this time pick a **PNG** image.
5. **Observe:** the PNG loads as "Your photo", but a banner says **"Instagram can't take this photo — Instagram only takes JPG photos. This one is a PNG."** and **Generate post is disabled** while Instagram is the target.
- **Expected:** one consistent rule. If only JPG posts to Instagram, step 3's toast should say **"Choose a JPG photo"**, and PNG should be refused at selection with the same message (or auto-converted).
- **Actual:** two different rules — step 3 says "JPG or PNG", step 5 says "JPG only".

### B2-11 — Picker lets users choose formats the app refuses (🟡)
1. Studio → New post → **Add a photo**.
2. **Observe:** the gallery shows JPG, PNG, GIF, BMP **and WEBP** as selectable.
3. Select any non-JPG → it's rejected (B2-10).
- **Expected:** open the picker with an **`image/jpeg`** filter so only postable images are selectable.
- **Actual:** opened with broad `image/*`; 4 of 5 shown formats are then rejected.

### B2-12 — "Next post" card stale after a scheduled post fires (🟡)
1. Schedule a post for a near time, let it auto-publish.
2. Return to **Studio home**.
- **Expected:** the "Next post" card clears or shows the *next* upcoming post.
- **Actual:** it still shows the just-published post's time (e.g. "Next post — Today, 4:10 PM"). Posts → Posted is correct; only the home card is stale until reload.

### B2-1 — Studio Instagram OAuth opens external Chrome (🟠)
1. Studio → connect Instagram (first-time grant).
2. **Observe:** the OAuth opens the **external Chrome app**, not an in-app Custom Tab. On a fresh device, Chrome's own "Make Chrome your own" onboarding appears and blocks the flow; the redirect back into the app is fragile.
- **Expected:** use a **Chrome Custom Tab / in-app browser** so login stays inside the app.

### B2-2 — Profile bottom-nav tab has a small/misaligned hit target (🟠)
1. From any screen, tap the **profile avatar** tab (far-right bottom nav).
2. Tap near the top of the icon (y ≈ 2235) or toward the right edge (x ≈ 1017).
- **Expected:** opens Profile from anywhere in the tab's cell (like Home/Explore/Studio).
- **Actual:** only a centre tap (~x900,y2250) works; other taps fall through to the card behind the nav bar. **Fix:** enlarge the tab's touch target to match the others.

### B2-3 — "Connected" wording inconsistent between Channels and Studio (🟡)
1. Channels → Instagram shows **"Connected"**.
2. Studio (same account) shows **"On your profile. Can't post yet."**
- **Expected:** one meaning, or qualify it (e.g. "Verified — enable posting in Studio").

### B2-4 — Version not bumped (🟠)
- A clearly different build still reports **versionName 1.0.0 / versionCode 1**. Bump both every build so QA/crash triage can tell builds apart.

### B2-6 — Add-package edit doesn't prefill the existing rate (🟡)
1. Home → an existing offer exists (e.g. **₹599 YouTube Video**).
2. Open **Add package** → Video shows "Already added" but the **rate field is empty** and counter reads "0 packages filled".
- **Expected:** load the existing ₹599 into the form for editing.

### B2-9 — Blank thumbnails in Comments → "Choose a post" list (🟡)
1. Studio → **Comments** → "Choose a post".
2. **Observe:** some rows show a generic image-placeholder instead of the post picture; the same images load fine in the post-detail header and in Posts.
- **Expected:** list thumbnails load like the detail view. *(Re-assessment: this looked intermittent — some rows did load on scroll — so it may be a lazy-load/caching delay rather than a hard failure. Worth a dev look at the list image loader.)*

---

## 8. Enhancement backlog — what we could ADD / ENHANCE (per feature tested)

Separate from bugs. Suggestions ranked rough-practical.

### Social Studio — New post / AI
- **Add:** accept **PNG/WEBP by auto-converting to JPG** before upload (removes the whole format friction).
- **Add:** a **"Save as draft and schedule later"** shortcut from the generate screen.
- **Add:** show the **AI credit count up-front** on the New post screen (today it's only in the footer).
- **Enhance:** the photo-format error should be **one clear sentence** naming the only accepted type and offering "convert for me".

### Scheduling
- **Add:** **multiple scheduled posts + a queue view** (today the flow handles them one at a time).
- **Add:** **"best time to post" suggestions** and recurring/weekly slots.
- **Enhance:** **auto-refresh Studio home** after a post fires (fixes B2-12) and show a "Posted ✓" confirmation/notification.
- **Enhance:** let the user pick/display a **timezone** rather than fixed "India time".

### Comments / moderation
- **Add:** a **unified inbox** across posts (today you pick one post at a time) with unread badges.
- **Add:** **quick-reply templates** and an "AI suggest reply" button.
- **Enhance:** blocked-words list could support **import/export** and **severity levels**.
- **Enhance:** show a **comment count per post** in the "Choose a post" list so empty posts are obvious (all currently say nothing until opened).

### Channels / connections
- **Enhance:** make **"Connected" vs "Can't post yet"** one consistent status with a clear next-step CTA (ties to B2-3).
- **Add:** a **health indicator** (token valid / expiring / re-auth needed) per channel.

### General
- **Add:** **version/build label** somewhere in Settings (ties to B2-4) for support.
- **Enhance:** standardize bottom-nav touch targets (ties to B2-2).

---

## 9. Everything tested in this build (quick index)
- **New-build diff** (nav, search, Channels, Finish-profile tracker, Pitch, Earnings, splash/spacing fixes) — §1
- **12 functional areas**, every reachable screen, no crashes — §4
- **Social Studio** full feature set (AI generate, approve gate, schedule, cancel, posts, comments, auto-hide) — §3
- **Scheduled auto-post** end-to-end, verified live on Instagram — §3
- **Photo-format acceptance** (7 formats) — §6
- **Not yet done:** comment reply/hide (needs a real comment to exist first) — §3
