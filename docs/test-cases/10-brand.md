# Package 10 — Brand role (company account)

Account: **tester01@yopmail.com** (Brand "Nexora10 / QATest"), Android.
Evidence: `../test-evidence/10-brand/`

Brand home differs from Influencer: **Find creators**, **Browse creators**, active **deals** (chat), **Edit profile** (company), no Earnings/Subscription in the account sheet.

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| BR-01 | Brand login | Sign out → login tester01 | Brand home loads | "Good afternoon, QATest", BRAND PROFILE Nexora10 | ✅ | 01 |
| BR-02 | Role on You page (#9) | You tab | Brand role shown | "Brand" chip + "Brand" label | ✅ not repro (#9) | 04 |
| BR-03 | Company description line breaks (#5) | Edit profile / You | Line breaks handled | Blank lines/segments preserved ("…hshs", "hhh", "hshshs") | ⚠️ #5 kept | 02, 04 |
| BR-04 | Saved description shown (#6) | Home/You | Real description shown | Shows actual description (not a default) | ✅ not repro (#6) | 01, 04 |
| BR-05 | Description char counter | Edit profile → type | Counter tracks Description | "8/120" counts **Company name** ("Nexora10"=8) but sits above Description → misleading; Description has no counter | ❌ BUG (new) | 02, 03 |
| BR-06 | Email toggles independence (#3) | Settings → toggle Deal updates | Only that switch changes | Others unaffected | ✅ not repro (#3) | 07 |
| BR-07 | Email change — trailing dot (#4) | Settings → Email → `qatester@comin.` | Rejected | Inline error (raw technical string) | ✅ rejected | 08 |
| BR-08 | Email change — no TLD (#4) | `qatester@comin` | Rejected | "Enter a valid email address." | ✅ rejected | 09 |
| BR-09 | Share profile (#23) | You → share icon → Share | Share a link/card | **Android share = "Sharing text"**, name+description only, **no link/card** | ❌ Reproduced (#23) | 05, 06 |
| BR-10 | Deal → chat | Home → deal "QA Tester One" | Opens conversation | Chat (Accepted) with history + input | ✅ | 10 |
| BR-11 | Chat image upload camera (#22) | Chat → image attach | Camera + Gallery | Opens **gallery/Photos picker only, no Camera** | ❌ Reproduced (#22) | 11 |
| BR-12 | Creator search (#1) | Find creators → "Bhawna" | Relevant results | Returns "Bhawna Bisht" | ✅ not repro (#1) | 14 |
| BR-13 | Discover/Saved tabs (#11) | Toggle Discover↔Saved | No dark highlight | Clean white-pill highlight; "No saved creators yet" | ✅ not repro (#11) | 12, 13 |
| BR-14 | Saved icon (#2) | Save creator → open profile | Consistent icon | Filled-blue bookmark consistent on card ↔ profile | ✅ not clearly repro (#2) | 15, 16 |
| BR-15 | Request collaboration / offer (#15,#16) | Creator → Request collaboration | Offer/package flow | ⏳ Not yet deep-tested (delivery options / duplicate-title) | ⏳ | — |

**Confirmed defects (Brand):** #23 (share = text, no link), #22 (chat image gallery-only), BR-05 (description counter mislabeled).
**Not reproduced on Android/Brand:** #1, #2, #3, #4, #6, #9, #11.
**Error-message inconsistency (#26):** email-change shows a raw validator string for one invalid case and a friendly message for another.
