# Package 09 — Settings (Account / Security)

Evidence: `../test-evidence/09-settings/`

Reached via: **You** → gear (⚙) → **Settings**.
Sections: **Account** (Email, Change password), **Email me about** (3 toggles), **Security** (Sign out of all devices), **Delete account**.

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| ST-01 | Settings renders | Open Settings | Account / Email me about / Security / Delete account | As expected | ✅ | 01-settings-screen.png |
| ST-02 | Email toggles independence | Toggle "News from Social Hike" | Only that switch changes (Issue #3) | Others unaffected — **#3 not reproducible** | ✅ | 02-toggle-no-cross-effect.png |
| ST-03 | Open Change password | Tap "Change password" | Sheet: Current + New password, Save | As expected | ✅ | 03-change-password-sheet.png |
| ST-04 | Change-password eye icon | Type pwd → toggle eye | Reveal/hide matches icon (Issue #10) | ⏳ Needs careful re-check (eye default = open-eye) | ⏳ | 03-change-password-sheet.png |
| ST-05 | New password strength hint | Focus New password | "8+ characters, a letter and a number" shown | As expected | ✅ | 03-change-password-sheet.png |
| ST-06 | Settings bottom-sheet scrim | Open any sheet | Expected dimmed background (Issue #8) | Scrim present — looks intentional on Android | ⚠️ | 03-change-password-sheet.png |
| ST-07 | Sign out of all devices | Tap it | Confirmation + sign out everywhere | ⏳ Not yet tested | ⏳ | — |
| ST-08 | Delete account | Tap it | Confirmation flow | ⏳ Not tested (destructive) | ⏳ | — |
| ST-09 | Change email | Tap Email → change | Valid-email enforcement (Issue #4 on iOS/Brand) | ⏳ Not yet tested | ⏳ | — |

**Notes:** Issue #3 verified fixed on Android/Influencer (ST-02). Issue #10 (inverted eye) still to be confirmed carefully. Issue #8 overlay appears to be the standard bottom-sheet scrim.
