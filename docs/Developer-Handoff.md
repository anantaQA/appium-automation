# Social Hike — QA Handoff to Development

**From:** QA (automation + exploratory) · **Build tested:** Android app **v1.0.0 (build 1)** `com.socialhike.app`
**Roles tested:** Influencer (tester03) + Brand (tester01) · **Date:** 2026-12-17
**Web app seen via in-app webview:** v0.1.1 (MobileAppCodex Pvt Ltd)
Full detail: `docs/Issue-Tracker.md`, `docs/Bug-Report.md`, evidence in `docs/test-evidence/`.

> ⚠️ All results are from Android build 1. If a newer build exists, please re-verify the regressions before closing.

## 1. Please re-open — marked "Done" but still reproducing on Android
| # | Bug | Evidence |
|---|---|---|
| 19 | Profile/cover photo picker still has **no Camera** option (gallery only) | 08-profile/06 |
| 20 | Set-Up-Payout required fields still have **no `*`** marker | 06-home/08 |

## 2. New, high-priority (money path broken in the native app)
| # | Bug | Evidence |
|---|---|---|
| 31 | **"Negotiate"** opens an in-app webview of the public site **logged out** — session not carried, user must log in again | 11-collaboration/02 |
| 32 | **"Add to Cart"** opens the same **logged-out webview**; button reads "Log in required" to an already-logged-in user → cart/checkout unreachable natively | 11-collaboration/03 |

These block the core brand→creator purchase flow from inside the app. The native **"Request collaboration"** form works; Negotiate/Add-to-Cart should either be native or open the webview with the session passed through (SSO/deep-link token).

## 3. Confirmed open bugs (Android)
5 (description keeps blank lines), 22 (chat image – no camera), 23 (Share = text, no link/card), 24 (sign-up carries password plaintext), 25 (text clipped behind avatar), 26 (toast vs inline validation), 27 (name error reuses placeholder), 28 ("&"-joined category list), 29 (password stays revealed), 30 (description char-counter mislabeled), 33 (generic combined validation message on request-collab).

## 4. Marked "Failed" by dev but PASS on Android → re-target to iOS
| # | Note |
|---|---|
| 12 | Full-size image viewer works on Android |
| 13 | Sign-out shows a confirmation dialog on Android |

## 5. Not reproducible on Android → please verify on iOS (platform divergence)
1, 2, 3, 4, 6, 7, 9, 10, 11, 17, 21. Several eye-icon / validation / highlight bugs appear **iOS-only** — Android behaves correctly. Recommend a dedicated iOS regression pass; QA here has no Mac/iOS device.

## 6. Still needs a live deal to verify
15 (delivery options), 16 (duplicate package-title), 18 (incomplete-profile action links on Subscription).

## 7. What QA needs from you
- An updated **`.ipa`** + test Brand & Influencer logins, so iOS items can be run on a cloud device farm (BrowserStack/LambdaTest).
- Confirmation of the intended behaviour for Negotiate / Add to Cart (native vs web-with-session).
- The build/version the "Done" fixes landed in.

## Count
**15 confirmed defects** (2 regressions, 2 new high-priority, 11 other) · **2 mislabeled (iOS)** · **11 to verify on iOS** · **3 pending a live deal**.
