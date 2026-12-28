# Package 08 — Profile (You) / Account / Logout

Evidence: `../test-evidence/08-profile/`

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| PR-01 | Profile renders | Tap **You** | Header, Edit profile, Total reach, Portfolio/Offers/Platforms | As expected | ✅ | 01-BUG-avatar-text-overlap.png |
| PR-02 | Avatar overlap | Observe header + account sheet | Clean avatar | Stray clipped text renders **behind** avatar | ❌ BUG-2/#25 | 01-BUG-avatar-text-overlap.png |
| PR-03 | Category separator copy | Observe subtitle | Comma-separated categories | Joined with "&" (ambiguous) | ❌ BUG-5/#28 | 01-BUG-avatar-text-overlap.png |
| PR-04 | Account sheet | Tap gear | Earnings, Subscription, Notifications, Settings, Sign out | As expected | ✅ | 02-account-settings-sheet.png |
| PR-05 | Sign out confirm | Tap **Sign out** | Confirmation dialog | "Sign out on this device? …" Sign out / Cancel | ✅ (contradicts Issue #13) | 03-signout-confirm.png |
| PR-06 | Sign out completes | Confirm Sign out | Logged out → Welcome | As expected | ✅ | 04-after-signout-welcome.png |
| PR-07 | Edit profile form | Tap Edit profile | Editable fields, photo upload (Issues #7, #19) | ⏳ Not yet tested | ⏳ | — |
| PR-08 | Offers tab | Tap Offers | Offers list | ⏳ Not yet tested | ⏳ | — |
| PR-09 | Platforms tab | Tap Platforms | Connected platforms | ⏳ Not yet tested | ⏳ | — |
| PR-10 | Share profile | Tap share | Share link/card, not just text (Issue #23) | ⏳ Not yet tested | ⏳ | — |
| PR-11 | Subscription | Account sheet → Subscription | Plan + incomplete-profile links (Issue #18) | ⏳ Not yet tested | ⏳ | — |

**Defects:** BUG-2/#25 (avatar overlap), BUG-5/#28 (category "&"). **Note:** PR-05 shows Sign-out **does** confirm on Android (Issue #13 not reproduced here).
