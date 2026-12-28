# Social Hike — Consolidated Issue Tracker

Combines the manual issues found by the QA team (iOS = **Brand** login, Android = **Influencer** login) with the issues found during this automated/exploratory session (Android **Influencer**, tester03@yopmail.com).

**Environment note:** This session runs on **Android only** (Windows host — no Mac for iOS). It was tested in **both roles**: Influencer (tester03) and **Brand (tester01@yopmail.com, "Nexora10/QATest")**. Only iOS-specific items remain unverifiable. Evidence paths are relative to `docs/test-evidence/`; Brand evidence is in `10-brand/`.

| No. | Issue (short) | Found on | Team status | Verified this session | Evidence |
|---|---|---|---|---|---|
| 1 | Creator search returns no relevant profiles | iOS/Brand | Done | ✅ **Not reproducible (Brand/Android)** — "Bhawna" → "Bhawna Bisht"; "Nike" → correct brand | 10-brand/14, 07-explore/06 |
| 2 | "Saved" icon not consistent across creator profiles | — | (open) | ✅ **Not clearly reproduced (Brand/Android)** — bookmark fills blue on save and stays consistent card ↔ profile | 10-brand/15, 16 |
| 3 | Toggling one Settings switch highlights another | iOS/Brand | Done | ✅ **Not reproducible** (Influencer AND Brand — toggling one leaves others unchanged) | 09-settings/02, 10-brand/07 |
| 4 | Invalid email domain accepted on email change (`…comin.`) | iOS/Brand | (open) | ✅ **Not reproducible (Brand/Android)** — `…comin.` and `…comin` both rejected inline. ⚠️ error styles inconsistent (raw validator string vs friendly) → see #26 | 10-brand/08, 09 |
| 5 | Description field keeps blank spaces/line breaks (company profile) | iOS/Brand | (open) | ⚠️ **Reproduced (Brand/Android)** — blank lines/segments ARE kept in company description | 10-brand/02, 04 |
| 6 | Saved company description not shown (shows default) | iOS/Brand | Done | ✅ **Not reproducible (Brand/Android)** — Home card + You page show the real saved description | 10-brand/01, 04 |
| 7 | User cannot update complete profile | iOS/Brand | (open) | ✅ **Not reproducible** — edited headline + saved ("Saved. Your profile is updated."); persists | 08-profile/07, 08 |
| 8 | Dark overlay appears behind Settings options | iOS/Brand | Done | ⚠️ Expected scrim behind bottom-sheets observed (Change password) — looks intentional on Android | 09-settings/03 |
| 9 | Brand/Agency role not reflected on "Your" page | iOS/Brand | Done | ✅ **Not reproducible for Brand (Android)** — "Brand" chip + label shown on You page (Agency role untestable) | 10-brand/04 |
| 10 | Change-password eye icon inverted | iOS/Brand | Done | ✅ **Not reproducible on Android** — masked→open-eye, revealed→slashed-eye (correct convention) | 09-settings/04, 05 |
| 11 | Unwanted dark highlight on Discover & Saved tabs | — | (open) | ✅ **Not reproducible (Brand/Android)** — clean white-pill highlight on Discover/Saved toggle, no dark artifact | 10-brand/12, 13 |
| 12 | No full-size view of profile/background image | — | Failed | ✅ **Not reproducible on Android** — full-size viewer opens for brand cover AND portfolio images | 07-explore/08 |
| 13 | Sign out redirects without confirmation | — | Failed | ✅ **Not reproducible on Android** — Sign out shows a confirm dialog | 08-profile/03 |
| 14 | Notification popup doesn't auto-dismiss | iOS/Brand | Done | ⚠️ Post-login notification is the **OS permission dialog** (needs user action by design) | 06-home/01 |
| 15 | Inconsistent options under "Where will you deliver it?" (IG/UGC) | iOS/Brand | Done | ⏳ Influencer Add-package shows "You post" (IG) + "The brand posts" (UGC); Brand deal-flow to verify | 06-home/03 |
| 16 | Wrong validation message when package title already entered | iOS/Brand | Done | ⚠️ Influencer Add-package title validation is **inline & correct** ("Enter a package title."); Brand duplicate-title case to verify | 06-home/06 |
| 17 | Price field allows >2 decimal places | iOS/Brand | Done | ✅ **Not reproducible on Android** — "99.9999" capped to "99.99"; negative rejected | 06-home/04, 05 |
| 18 | Missing action links for incomplete-profile items on Subscription | iOS/Brand | Done | ⚠️ Subscription shows plan picker (active Quarterly plan); no incomplete-profile checklist in this state | 06-home/11 |
| 19 | No Camera + Gallery options for profile/cover photo | iOS/Brand | Done | ✅ **Reproduced** — profile photo opens the gallery/Photos picker only; no Camera-capture option | 08-profile/06 |
| 20 | Missing `*` on required Set-Up-Payout fields | iOS/Brand | Done | ✅ **Reproduced** — Identity/Address/Bank fields have no `*`; only "Address line 2 (optional)" labeled | 06-home/08 |
| 21 | Inverted eye icon in Account Number field (Payout) | iOS/Brand | Done | ✅ **Not reproducible on Android** — masked→open-eye, revealed→slashed-eye (correct) | 06-home/09, 10 |
| 22 | Chat image upload has no Camera option | — | (open) | ✅ **Reproduced (Brand/Android)** — deal chat image-attach opens gallery/Photos picker only; no Camera | 10-brand/11 |
| 23 | Share Profile shares only text, not a link/card | — | (open) | ✅ **Reproduced (Brand/Android)** — Share opens Android "Sharing text" with name+description only; no link/card | 10-brand/05, 06 |
| 24 | Login → Sign-up carries over password in plaintext | **Android/Influencer (this session)** | New | ✅ **Reproduced** | 05-signup/01 |
| 25 | Text clipped behind profile avatar | **Android/Influencer** | New | ✅ **Reproduced** | 08-profile/01 |
| 26 | Validation feedback inconsistent (toast vs inline) | **Android/Influencer** | New | ✅ **Reproduced** | 03-login/02, 07-explore/05 |
| 27 | Name-required error reuses placeholder text | **Android/Influencer** | New | ✅ **Reproduced** | 05-signup/02 |
| 28 | Category list joined with "&" is ambiguous | **Android/Influencer** | New | ✅ **Reproduced** | 08-profile/01 |
| 29 | Password stays revealed across actions | **Android/Influencer** | New | ✅ **Reproduced** | 03-login/04 |
| 30 | Char counter ("8/120") sits above Description but counts Company name | **Android/Brand (this session)** | New | ✅ **Reproduced** — counter is mislabeled/misplaced; Description itself has no counter | 10-brand/02, 03 |
| 31 | "Negotiate" (package) opens a **logged-out webview** of the public site, not a native flow | **Android/Brand (this session)** | New | 🔴 **Reproduced** — session not carried; user must log in again on web. Core monetization action broken in-app | 11-collaboration/02 |
| 32 | "Add to Cart" opens the same **logged-out webview** and shows "Log in required" to a logged-in user | **Android/Brand (this session)** | New | 🔴 **Reproduced** — cart/checkout unreachable from the native session | 11-collaboration/03 |
| 33 | Request-collaboration validation is one generic combined error, not per-field | **Android/Brand (this session)** | New | ⚠️ Minor — "Enter the campaign details, a positive price, and 1–100 deliverables." doesn't point to the bad field | 11-collaboration/05 |
| 34 | **Splash/launch screen differs by platform & themes clash on close→reopen** | **Android + iOS (this session)** | New | 🟠 **Android splash = bare white + logo only** (no wordmark/tagline/spinner); **iOS splash = dark branded** ("socialhike", "Good things start with a hello.", spinner, "A LITTLE CLOSER."). Dark iOS splash → light app = jarring flash. Logged-in session DOES resume Home (good). Copy "…start with a hello." vs signup "…start here." | 12-ui-audit/06, user photo |

## Legend
✅ Verified / reproduced · 🚫 Not verifiable in this environment (iOS or Brand-only) · ⏳ Reachable as Influencer but not yet deep-tested · ⚠️ Observed, nuance noted

## Notable cross-checks (Android/Influencer this session)
- **Eye icons #10 & #21 are BOTH correct on Android** (masked→open-eye, revealed→slashed-eye). The team found both inverted on iOS/Brand → the inversion is most likely **iOS-specific** (SF Symbols `eye`/`eye.slash` swap). Worth a focused iOS re-check.
- **#12 (full-size image) and #17 (price decimals) also pass on Android** but were Failed/Done-as-bug on iOS/Brand → another platform split; prioritise an **iOS regression pass**.
- **#13 contradiction:** team marked Sign-out as *Failed*; on Android Sign out **does** confirm ("Sign out on this device?"). Likely platform/role difference.
- **#3** and **#7** confirmed working on Android/Influencer.
- Pattern across #10/#12/#13/#17/#21: several iOS/Brand bugs do **not** reproduce on Android → the two platforms are diverging; each needs its own regression suite.

## Non-functional / system observations (this session)
- **STABILITY (env):** During normal navigation the app's render surface + touch input froze (frozen frame, taps ignored); recovered only after a full emulator cold-boot. Matches the earlier **Impeller/GPU stall** seen in setup. May be emulator-specific — **must be re-checked on a physical device**; if reproducible there it is a release blocker.
- **Integration:** Payout "Set up payouts" integrates **Razorpay** (external KYC/bank verification). Profile save, package create, and subscription all round-trip to the backend successfully (data persists across app relaunch — login/session survived a cold boot).
- **Validation consistency (#26):** inline errors on login, package-title, report; but **toast** on profile-save. Inconsistent feedback pattern app-wide.

## Brand-role session results (tester01 — now completed)
Tested the full Brand side: home, Find creators (Discover/Saved, search, save), creator profile, deal chat, Edit company profile, Settings (email change, toggles), Share. Package doc: [`test-cases/10-brand.md`](test-cases/10-brand.md).

**Confirmed Brand defects:** #5 (description keeps blank lines), #22 (chat image = gallery only, no camera), #23 (Share = text, no link/card), #30 (description char-counter mislabeled).
**Not reproduced on Brand/Android:** #1 (creator search), #2 (saved icon), #3 (toggle cross-effect), #4 (invalid email accepted), #6 (saved description), #9 (role shown), #11 (tab highlight).
**Still iOS-only / unverifiable here (no Mac):** the iOS-specific inversions and platform splits noted below. #15 (delivery options) and #16 (duplicate package-title) need a live Brand↔Creator deal/offer to exercise end-to-end — not yet driven.

## Summary of confirmed defects (both roles, Android)
Influencer: #19 (no camera for profile photo), #20 (payout fields missing `*`), #24 (signup carries password), #25 (text clipped behind avatar), #26 (toast vs inline inconsistency), #27 (name error reuses placeholder), #28 ("&" category list), #29 (password stays revealed).
Brand: #5, #22, #23, #30.
