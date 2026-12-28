# Package 07 — Explore / Discover brands

Evidence: `../test-evidence/07-explore/`

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| EX-01 | Tab renders | Tap **Explore** | Discover brands, search, chips, brand cards | As expected | ✅ | 01-discover-brands.png |
| EX-02 | Open brand | Tap a brand card | Brand detail (About, Categories, Links) | As expected | ✅ | 02-brand-detail.png |
| EX-03 | Overflow menu | Tap "…" on brand | Block / Report | As expected | ✅ | 03-block-report-menu.png |
| EX-04 | Report form | Tap Report | Reason chips + description + Send | As expected | ✅ | 04-report-form.png |
| EX-05 | Report validation | Send report, no reason | Must require a reason | Inline error "Pick what's wrong." | ✅ | 05-report-validation.png |
| EX-06 | Search brands/creators | Type in search | Relevant results (Issue #1) | ⏳ Not yet tested | ⏳ | — |
| EX-07 | Category chip filter | Tap a category | Filter results | ⏳ Not yet tested | ⏳ | — |
| EX-08 | Tab dark-highlight | Switch Discover/Saved tabs | No unwanted dark highlight (Issue #11) | ⏳ Not reproduced on chips so far | ⏳ | 01-discover-brands.png |
| EX-09 | Saved icon consistency | View Saved across profiles | Consistent icon (Issue #2) | ⏳ Not yet tested | ⏳ | — |
| EX-10 | Full-size image view | Tap brand cover/avatar | Open full-size (Issue #12) | ⏳ Not yet tested | ⏳ | — |

No defects confirmed; EX-06..EX-10 relate to open issues #1, #2, #11, #12.
