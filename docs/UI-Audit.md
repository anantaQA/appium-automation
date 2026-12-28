# Social Hike — UI / UX Audit (Android, from app start)

**Build:** v1.0.0 (build 1) `com.socialhike.app` · **Date:** 2026-12-17 · Evidence: `test-evidence/12-ui-audit/`
Walkthrough order = how a new user meets the app. Severity: 🔴 breaks/blocks · 🟠 noticeable · 🟡 polish.
UI-* = new UI finding this pass. Items that map to the issue tracker are cross-referenced.

---

## 0. Splash / cold start (close → reopen)  (`06-android-splash…`, `07-onboarding…`, `08-loggedin-resumes-home`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| #34 / UI-0a | 🟠 | **Splash differs by platform:** Android = **bare white screen + blue logo only** (no wordmark, tagline or spinner → looks unfinished); iOS = **dark branded splash** ("socialhike" + "Good things start with a hello." + spinner + "A LITTLE CLOSER.") | Give Android the same branded splash |
| #34 / UI-0b | 🟡 | **Theme clash:** iOS splash is **dark**, the app (Welcome/Login/Home cards) is **light** → a dark→light **flash** on every reopen | Match splash theme to the app's first screen |
| UI-0c | 🟡 | **Copy drift:** splash "Good things start **with a hello.**" vs sign-up heading "Good things start **here.**" | One line, used consistently |
| UI-0d | 🟡 | Cold-start splash **lingers several seconds** (and can hang with the Impeller/GPU stall) — the intermittent "it's stuck" the user notices | Profile first-frame; add a timeout/retry |
| ✅ | | **Logged-in session resumes straight to Home** on reopen — no re-login/re-onboarding (correct) | — |
| UI-0e | 🟡 | Logged-**out** relaunch shows the **onboarding carousel** — verify it only appears on first install, not every launch | Persist "onboarding seen" flag |

## A. Welcome screen  (`01-welcome-chip-overlap`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| UI-1 | 🟡 | Orbit category chips **"Lifestyle" and "Home décor" overlap** at the bottom | Space/stagger the chips; clamp to safe orbit positions |
| UI-2 | 🟡 | Decorative letter-avatars (S/R/A/M/K) carry no meaning; look like real users | Use brand marks or faces, or label them |
| ✅ | | Strong hierarchy: headline + blue primary "Create an account" + outline secondary | — |

## B. Login screen  (`02-login-brandname-terms-plain`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| UI-3 | 🟠 | **Brand name is inconsistent**: logo "socialhike" (one word, lowercase) vs footer **"Social Hike"** (two words). Also "SocialHike" elsewhere | Pick one wordmark and use it everywhere |
| UI-4 | 🟠 | **Terms & privacy is plain, non-tappable text** (legal link missing) | Make "terms" and "privacy policy" tappable links |
| UI-5 | 🟡 | Heading **"H e l l o" has very wide letter-spacing**, unlike the tight headings on every other screen ("Good things start here.") | Standardize heading tracking in the type scale |
| UI-6 | 🟡 | Password placeholder "A little secret, just for you" is cute but **gives no rules** (min length, etc.) | Add a helper line with password requirements |
| → #26 | 🟡 | Validation shows as a **transient toast**, inconsistent with inline errors elsewhere | One inline style app-wide |
| → #29 | 🟡 | Revealed password **stays revealed** through submit / navigation | Re-mask on submit/navigate |

## C. Sign-up screen  (`03-signup-footer-truncated`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| UI-7 | 🟠 | Footer legal line is **cut off** ("…terms and privacy" — "policy." missing) at screen bottom | Fit/scroll the footer; it clips on this density |
| → #24 | 🟠 | Coming from Login, **email + password pre-fill and password shows unmasked** | Fresh form; never carry a password |
| → #27 | 🟡 | Empty-name error **reuses the placeholder** "What should we call you?" | Real error copy |
| UI-8 | 🟡 | Heading style differs from Login (tight vs spaced) → inconsistent auth set | Align the two auth screens |

## D. Home / dashboard
| ID | Sev | Issue | Fix |
|---|---|---|---|
| → #14 | 🟡 | First-run notification is the **OS permission dialog** (needs a tap) — expected, but pair with an in-app primer | Add a soft pre-prompt |
| → #20 | 🟠 | Set-Up-Payout: **required fields lack `*`**; only "optional" is labeled | Mark required fields |
| → #17 | ✅ | Price field now caps 2 decimals / rejects negatives (fixed) | — |

## E. Explore / Find creators
| ID | Sev | Issue | Fix |
|---|---|---|---|
| UI-9 | 🟠 | Creator cards show **app-screenshot "portfolio" images** (seed data) that look broken | Content, not UI — but add image validation/empty state |
| → #11 | ✅ | Discover/Saved toggle highlight is a clean white pill (no dark artifact on Android) | — |
| → #2 | ✅ | Saved bookmark fills blue consistently card↔profile | — |
| UI-10 | 🟡 | "New" badge + "from ₹9,000" and bookmark compete in the card footer | Tighten card footer rhythm |

## F. Creator profile / package  (money path)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| → #31 | 🔴 | **"Negotiate" opens a logged-out webview** of the public site | Native flow, or pass session into webview |
| → #32 | 🔴 | **"Add to Cart" → logged-out webview**; button reads "Log in required" to a logged-in user | Same; and fix the misleading label |
| → #33 | 🟡 | Request-collab empty submit shows **one generic combined error** | Per-field inline errors |
| ✅ | | Native "Request collaboration" brief form is clean and complete | — |

## G. Brand profile ("You")  (`04-profile-desc-blank-gap`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| → #5 | 🟠 | **Description keeps blank lines** → a large empty gap mid-card | Trim/normalize; clamp with "see more" |
| → #30 | 🟡 | "8/120" **counter sits above Description but counts Company name** | Move/relabel the counter |
| → #25 | 🟡 | Stray location text **clipped behind the avatar** (z-order) | Fix layering |
| → #28 | 🟡 | Categories joined by **"&"** are unreadable | Comma-separate |
| → #9 | ✅ | "Brand" role chip shows correctly | — |
| ✅ | | "View as creator" preview is a nice touch | — |

## H. Settings / account  (`05-signout-confirm`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| → #10, #21 | ✅ | Password + account-number eye icons correct on Android | — |
| → #3 | ✅ | Toggles are independent (no cross-highlight) | — |
| → #13 | ✅ | Sign-out shows a confirm sheet | — |
| UI-11 | 🟡 | Sign-out confirm uses a **blue** primary; some users read blue as "safe/continue" for a leave action | Consider neutral styling |
| → #22, #23 | 🟠 | Chat image = gallery only (no camera); Share = text only (no link/card) | Add camera; share a real link/card |

---

## I. More screens swept  (`09-editprofile…`, `10-notifications…`, `11-filters…`)
| ID | Sev | Issue | Fix |
|---|---|---|---|
| UI-12 | 🟡 | **Edit-profile floating labels overlap the input's top border** (label text cuts through the stroke) | Add the notch/gap for floating labels |
| UI-13 | 🟠 | **Notifications aren't grouped per conversation** → many repetitive "New message from QA Tester One / hi" rows (spammy) | Collapse per sender/deal with a count |
| UI-14 | 🟡 | Notification timestamps show only a **day ("Mon") with no time**, under a single "EARLIER" group → same-day order unclear | Add time + Today/Yesterday grouping |
| UI-15 | 🟡 | Filters **"Sort by" row clips "Best engagement"** at the edge with no scroll affordance | Fade/arrow or wrap the chips |
| ✅ | | Filters sheet itself is well structured (type/sort/platform/followers/engagement/price/city) | — |

## Cross-cutting UI themes (fix once, help everywhere)
1. **One wordmark** — "socialhike" vs "Social Hike" vs "SocialHike" must become one (UI-3).
2. **One validation pattern** — inline, per-field, persistent (not toasts) (#26, #33).
3. **Type scale** — standardize heading tracking/weights; the auth screens disagree (UI-5, UI-8).
4. **Tappable legal links** everywhere they appear (UI-4), and don't clip the footer (UI-7).
5. **Image handling** — camera + gallery on every uploader (#19, #22); validate/empty-state portfolio images (UI-9).
6. **Text safety** — trim blank lines, clamp long text, fix z-order and counters (#5, #25, #30).
7. **Session continuity** — never drop users to a logged-out web page from inside the app (#31, #32).

## Top UI enhancements (priority order)
1. 🔴 Keep Negotiate/Add-to-Cart **in-session** (native or SSO webview) — biggest UX break.
2. 🟠 Unify the **wordmark, validation, and type scale** (design-system consistency).
3. 🟠 **Camera + Gallery** and **real share links** across the app.
4. 🟡 Polish: chip overlap, footer clipping, card footer rhythm, counter label, avatar z-order, "&" lists, password re-mask + helper text.
5. 🟡 Add **skeleton loaders, empty states, and success/undo toasts** for a more finished feel.
