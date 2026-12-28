# Package 04 — Forgot password

Evidence: `../test-evidence/04-forgot-password/`

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| FP-01 | Open sheet | Tap **Forgot password?** | Bottom sheet, email pre-filled | As expected | ✅ | 01-forgot-sheet.png |
| FP-02 | Send reset | Tap **Send reset link** | Confirmation, no enumeration | "If … has an account, a reset link is on its way." | ✅ | 02-reset-link-sent.png |
| FP-03 | Invalid email | Clear email, enter invalid → Send | Validation | ⏳ Not yet tested | ⏳ | — |

No defects confirmed; FP-03 pending.
