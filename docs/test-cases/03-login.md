# Package 03 — Login

Evidence: `../test-evidence/03-login/`

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| LG-01 | Form renders | Open login | Email, Password (eye), Forgot, Sign in, Google, Apple, Create account | As expected | ✅ | 01-login-form.png |
| LG-02 | Empty submit | Tap Sign in, no input | Validation shown | Toast "Please enter a valid email address." | ✅ | — |
| LG-03 | Invalid email format | Email `notanemail` + pwd → Sign in | Email validation | Toast "Please enter a valid email address." | ✅ | 02-invalid-email-toast.png |
| LG-04 | Empty password | Valid email, empty pwd → Sign in | Password validation | Toast "Please enter your password." | ✅ | 03-empty-password-toast.png |
| LG-05 | Show/hide password | Type pwd → tap eye | Reveals, icon toggles | As expected | ✅ | 04-show-password-toggle.png |
| LG-06 | Wrong password | Valid email + wrong pwd → Sign in | Generic error, no enumeration | Toast "Invalid email or password" | ✅ | 05-wrong-password-toast.png |
| LG-07 | Valid login | Correct credentials → Sign in | Lands on Home | Home dashboard shown | ✅ | ../06-home/02-home-dashboard.png |
| LG-08 | Password stays revealed | After LG-05, submit/navigate | Should re-mask | Stays revealed across actions | ❌ BUG-6/#29 | 04-show-password-toggle.png |

**Defects:** BUG-6 / Issue #29 (password stays revealed). See [Bug-Report](../Bug-Report.md).
