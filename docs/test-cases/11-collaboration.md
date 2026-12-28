# Package 11 — Collaboration / Negotiation / Cart / Subscription

Account: **tester01** (Brand). Evidence: `../test-evidence/11-collaboration/`.
Covers the money path: how a brand engages a creator (request / negotiate / cart / checkout) and where subscription sits.

| ID | Title | Steps | Expected | Actual | Status | Evidence |
|---|---|---|---|---|---|---|
| CL-01 | Package panel on creator page | Explore → creator → package | Price, delivery, revisions, CTAs | UGC Photo ₹4,656, 7-day, 1 revision, Negotiate + Add to Cart | ✅ | 01 |
| CL-02 | **Negotiate** button | Tap Negotiate | Native negotiation / offer screen | ❌ Opens **in-app webview of public site, logged OUT** ("Log in", "Get Started", "Create a free account") | 🔴 BUG #31 | 02 |
| CL-03 | **Add to Cart** button | Tap Add to Cart (logged in) | Item added to cart | ❌ Opens same **logged-out webview**; label even reads "Add to Cart · **Log in required**" to a logged-in user | 🔴 BUG #32 | 03 |
| CL-04 | **Request collaboration** (native) | Creator → Request collaboration | Native brief form | ✅ Works — Campaign title, Product/service, Deliverables (0/4000), Custom offer "Choose", "You offer" price, Send request | ✅ | 04 |
| CL-05 | Request-collab validation | Send with empty form | Clear, per-field errors | ⚠️ One **generic combined** inline error: "Enter the campaign details, a positive price, and 1–100 deliverables." | ⚠️ BUG #33 | 05 |
| CL-06 | Custom offer / price negotiation | Request collab → set "You offer" | Brand can propose own price (negotiation) | ✅ Native custom-offer price is the real negotiation entry point (requires positive price, 1–100 deliverables) | ✅ | 04 |
| CL-07 | Deal → chat negotiation | Home → deal → chat | Message + attach to negotiate terms | ✅ Chat works (Accepted deal); image attach = gallery only (see #22) | ✅ / ⚠️ | 10-brand/10,11 |
| CL-08 | Subscription (Brand) | You → gear → Account | Subscription/billing entry | ℹ️ **No subscription for Brand** — Account has only Notifications, Settings, Sign out. Subscription is **creator-only** | ℹ️ by design | 07 |
| CL-09 | Subscription (Creator) | Influencer → Earnings/Subscribe | Plan picker + billing | ✅ Plan picker (active Quarterly ₹900); incomplete-profile items lack action links (#18) | ⚠️ #18 | 06-home/11 |
| CL-10 | "View as creator" preview | Brand You → View as creator | Preview brand's public page | ✅ Present — lets a brand preview how creators see them | ✅ | 06 |

## Model summary (how collaboration works in this app)
1. **Brand → creator:** *Request collaboration* (native brief + custom offer price) **or** package *Negotiate/Add to Cart* (currently web-only, logged out).
2. **Escrow:** web page states *"Payment is secured at checkout. Creator acceptance follows, and funds release after your approval."* → marketplace escrow via **Razorpay**.
3. **Negotiation:** happens through the custom-offer price on the request + the deal **chat** after acceptance.
4. **Monetization split:** creators pay a **subscription** (Creator Pass / plan); brands pay **per collaboration** at checkout.

## Confirmed defects here
🔴 #31 (Negotiate → logged-out web), 🔴 #32 (Add to Cart → logged-out web / "Log in required"), ⚠️ #33 (generic validation message).
