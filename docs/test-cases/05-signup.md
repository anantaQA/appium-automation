# Package 05 — Sign up

Evidence: `../test-evidence/05-signup/`

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| SU-01 | Form renders | Open sign-up | Name, Email, Password, Create account, social, Sign-in link | As expected | ✅ | 01-BUG-password-prefilled-plaintext.png |
| SU-02 | Password carried from Login (plaintext) | Type creds on Login → Create an account | Fresh empty form | Email + **password pre-filled & unmasked** | ❌ BUG-1/#24 | 01-BUG-password-prefilled-plaintext.png |
| SU-03 | Empty name | Create account, no name | Clear "name required" error | Toast reuses placeholder "What should we call you?" | ❌ BUG-4/#27 | 02-name-required.png |
| SU-04 | Existing email | Register an email that exists | Blocked with guidance | "You already have an account with this email." + Sign in instead | ✅ | 03-existing-email-handled.png |
| SU-05 | Invalid email format | Enter bad email → Create account | Validation | ⏳ Not yet tested | ⏳ | — |
| SU-06 | Password strength policy | Enter weak pwd (e.g. "123") | Reject per rule | ⏳ Not yet tested | ⏳ | — |

**Defects:** BUG-1/#24 (password carried in plaintext), BUG-4/#27 (name error text).
