# Social Hike — Exploratory Bug Report

| Field | Value |
|---|---|
| Application | Social Hike (Android), v1.0.0 (build 1) — `com.socialhike.app` |
| Platform | Android 17 (API 37) emulator, Flutter build |
| Tester account | tester03@yopmail.com (Influencer) · tester01@yopmail.com (Brand) |
| Date | 2026-12-17 |
| Related | [Test-Cases.md](Test-Cases.md) · evidence in `docs/test-evidence/` |

**Severity key:** 🔴 High · 🟠 Medium · 🟡 Low

---

## BUG-1 🟠 Medium — Login → Sign-up carries over the password in plaintext
- **Area:** Authentication (state management / privacy)
- **Pre-condition:** On the **Sign in** screen.
- **Steps to reproduce:**
  1. Type any email and password on the **Sign in** screen.
  2. Tap **"New here? Create an account"**.
- **Expected:** A fresh, empty Sign-up form (or email only). A password must never be pre-filled from another screen, nor shown unmasked.
- **Actual:** The Sign-up form opens with **both email and password pre-filled**, and the **password is displayed in plaintext** (the show/hide toggle state also carried over).
- **Impact:** On a shared or observed device, the previous value is exposed; also confusing UX.
- **Evidence:** `test-evidence/05-signup/01-BUG-password-prefilled-plaintext.png`

## BUG-2 🟠 Medium — Text clipped behind the profile avatar (rendering/z-order)
- **Area:** Profile (You) header + Account sheet
- **Steps to reproduce:**
  1. Log in → open the **You** tab (also visible after tapping the Settings gear → Account sheet).
- **Expected:** The circular avatar displays cleanly with nothing bleeding out behind it.
- **Actual:** A stray text label (appears to be a "…your location…" string) is rendered **underneath the avatar** and clipped by it. Reproduces on the profile header and on the account-sheet's small avatar.
- **Impact:** Looks broken/unpolished; consistent across screens.
- **Evidence:** `test-evidence/08-profile/01-BUG-avatar-text-overlap.png`, `02-account-settings-sheet.png`, `03-signout-confirm.png`

## BUG-3 🟡 Low — Inconsistent validation feedback (toast vs inline)
- **Area:** Forms (cross-cutting)
- **Steps to reproduce:** Trigger validation on Login/Sign-up, then on the Report form.
- **Expected:** One consistent validation style app-wide.
- **Actual:** Login & Sign-up show **transient toasts** (e.g. "Please enter a valid email address.", "Please enter your password."), while the Report form shows **inline red text** ("Pick what's wrong.").
- **Impact:** Inconsistent UX; toasts vanish quickly, are easy to miss, and are weaker for accessibility.
- **Evidence:** `03-login/02-invalid-email-toast.png`, `03-login/03-empty-password-toast.png`, `07-explore/05-report-validation.png`

## BUG-4 🟡 Low — Name-required error reuses the field placeholder
- **Area:** Sign-up validation
- **Steps to reproduce:** On Sign-up, leave **Your name** empty and tap **Create account**.
- **Expected:** A clear error, e.g. "Please enter your name."
- **Actual:** Error toast reads **"What should we call you?"** — the field's own placeholder text, not a real error message.
- **Evidence:** `test-evidence/05-signup/02-name-required.png`

## BUG-5 🟡 Low — Category list joined with "&" is ambiguous
- **Area:** Profile subtitle / category display
- **Steps to reproduce:** View the profile header or Account sheet.
- **Expected:** Multiple categories separated by commas (e.g. "Food & Drink, Entrepreneur & Business, Technology").
- **Actual:** Rendered as "Influencer · Food & Drink **&** Entrepreneur & Business **&** Technology" — the "&" between categories makes boundaries unreadable.
- **Evidence:** `test-evidence/08-profile/01-BUG-avatar-text-overlap.png` (subtitle visible)

## BUG-6 🟡 Low — Password stays revealed across actions
- **Area:** Login (security nit)
- **Steps to reproduce:**
  1. On Login, type a password and tap the eye to reveal it.
  2. Submit a (failed) login, or navigate to Sign-up.
- **Expected:** Re-mask the password on submit / navigation.
- **Actual:** The password stays visible through the failed login attempt and when moving to Sign-up (feeds BUG-1).
- **Evidence:** `test-evidence/03-login/04-show-password-toggle.png`, `05-signup/01-BUG-password-prefilled-plaintext.png`

## BUG-7 🟠 Medium — No Camera option for profile/cover photo (Influencer)
- **Area:** Profile → change photo (maps to tracker #19)
- **Steps to reproduce:** You → edit profile → tap avatar/cover → choose photo.
- **Expected:** Both **Take photo (Camera)** and **Choose from gallery**.
- **Actual:** Opens the **gallery/Photos picker only**; no camera-capture path.
- **Evidence:** `test-evidence/08-profile/06-photo-gallery-only-no-camera.png`

## BUG-8 🟡 Low — Required Payout fields missing the `*` marker (Influencer)
- **Area:** Earnings → Set up payouts (maps to tracker #20)
- **Steps to reproduce:** Home/account → Set up payouts → view Identity / Address / Bank fields.
- **Expected:** Required fields marked with `*` (only optional ones labeled "optional").
- **Actual:** No `*` on required fields; only **"Address line 2 (optional)"** is labeled — so required vs optional is unclear.
- **Evidence:** `test-evidence/06-home/08-payout-no-required-asterisk.png`

## BUG-9 🟠 Medium — Company description keeps blank lines / empty segments (Brand)
- **Area:** Brand → Edit company profile → Description (maps to tracker #5)
- **Steps to reproduce:** Edit the company description with blank lines between text → Save → reopen.
- **Expected:** Leading/trailing/line-break whitespace trimmed or normalized.
- **Actual:** Blank lines and empty segments are **preserved** verbatim in the saved description.
- **Evidence:** `test-evidence/10-brand/02-desc-linebreaks-counter.png`, `04-brand-role-shown.png`

## BUG-10 🟡 Low — Description char-counter mislabeled / misplaced (Brand)
- **Area:** Brand → Edit company profile (maps to tracker #30)
- **Steps to reproduce:** Open Edit profile; watch the "x/120" counter above **Description**.
- **Expected:** The counter above Description should count the Description text.
- **Actual:** The **"8/120"** counter shown above Description actually counts the **Company name** ("Nexora10" = 8 chars); the Description field has no counter of its own.
- **Evidence:** `test-evidence/10-brand/02-desc-linebreaks-counter.png`, `03-counter-stuck-while-typing.png`

## BUG-11 🟠 Medium — Chat image upload has no Camera option (Brand)
- **Area:** Brand → deal chat → image attach (maps to tracker #22)
- **Steps to reproduce:** Open an accepted deal → chat → tap image/attach.
- **Expected:** Camera + Gallery.
- **Actual:** Opens the **gallery/Photos picker only**; no camera capture.
- **Evidence:** `test-evidence/10-brand/11-chat-attach-gallery-only-no-camera.png`

## BUG-12 🟠 Medium — Share Profile shares only text, no link/card (Brand)
- **Area:** Brand → You → Share profile (maps to tracker #23)
- **Steps to reproduce:** You page → share icon → Share.
- **Expected:** A shareable **profile link / rich card**.
- **Actual:** Android share sheet opens as **"Sharing text"** containing only the name + description — **no URL, no card**. Recipients get plain text with no way to reach the profile.
- **Evidence:** `test-evidence/10-brand/05-share-preview-no-link.png`, `06-share-sheet-text-only.png`

---

## Open question (confirm with dev — not yet classified)
- **Terms & Privacy links:** The "By continuing you agree to Social Hike's terms and privacy policy" text appears as **plain, non-tappable text** on the auth screens. If these are meant to be links, that is a defect.

## Verified working (no defect)
Onboarding (3 pages + CTAs), Login validation (invalid/empty email, empty password), **wrong-password generic error (no account enumeration)**, show/hide password, valid login, **Forgot-password secure non-enumerating message**, Sign-up validation, **existing-email handling**, Explore (search bar, chips, brand cards, brand detail, Block/Report menu), **Report form reason validation**, Account sheet, **Sign out with confirmation** → returns to Welcome.

## Not bugs (environment / tooling)
- Junk/test data throughout (bios like "fxgchvjbkl", brand "Kjnkjn", "Nike" with a mismatched image) — test-environment seed data.
- Transient "WAS it" text seen in the name field during testing was an **adb-typing + keyboard autocorrect artifact**, not an app defect.

## Coverage note
Auth, navigation, profile, explore, report and logout were covered thoroughly. A second pass is still needed for: Home Quick actions, Creator Pass + payment flow, Edit profile, Offers/Platforms tabs, Subscription, Notifications settings, notification-bell list, Explore search/filter, Sign-up password-strength policy, and Google/Apple OAuth.
