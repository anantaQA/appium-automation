# Social Hike — Test Cases (by flow / package)

Test cases are split into one file per **flow (package)**, mirroring how the automation
code is organised by feature. Each file holds the flow's cases
(`ID · Title · Steps · Expected · Actual · Status · Evidence`) and links to its
screenshots under `../test-evidence/<nn>-<flow>/`.

| Package | Flow | File | Covers |
|---|---|---|---|
| 01 | Onboarding | [01-onboarding.md](01-onboarding.md) | 3-page carousel, Skip, Next, final CTA |
| 02 | Welcome / Auth choice | [02-welcome.md](02-welcome.md) | Create account / Sign in routing |
| 03 | Login | [03-login.md](03-login.md) | Validation, show/hide, wrong-pass, valid login |
| 04 | Forgot password | [04-forgot-password.md](04-forgot-password.md) | Reset-link sheet, non-enumerating message |
| 05 | Sign up | [05-signup.md](05-signup.md) | Validation, existing-email, state bleed |
| 06 | Home dashboard | [06-home.md](06-home.md) | Notification dialog, dashboard, quick actions |
| 07 | Explore | [07-explore.md](07-explore.md) | Brands, detail, Block/Report, search |
| 08 | Profile (You) | [08-profile.md](08-profile.md) | Profile, account sheet, sign out |
| 09 | Settings | [09-settings.md](09-settings.md) | Email, change password, toggles, security |
| 10 | Brand role | [10-brand.md](10-brand.md) | Find creators, search/save, deal chat, company profile, share |
| 11 | Collaboration / cart / subscription | [11-collaboration.md](11-collaboration.md) | Negotiate, Add to Cart, Request collaboration, escrow, subscription model |

**Status legend:** ✅ Pass · ❌ Fail (→ [Bug-Report](../Bug-Report.md)) · ⏳ Not yet tested · ⚠️ Observation

**Related docs:** [Issue-Tracker.md](../Issue-Tracker.md) · [Bug-Report.md](../Bug-Report.md)

## Environment
| Item | Value |
|---|---|
| Build | Social Hike v1.0.0 (build 1) — `com.socialhike.app` (Flutter) |
| Device | Android 17 (API 37) emulator `Medium_Phone`, 1080×2400 |
| Role | Influencer (tester03@yopmail.com) **and** Brand (tester01@yopmail.com) |
| iOS | Not covered here (needs Mac); several iOS bugs do not reproduce on Android |
