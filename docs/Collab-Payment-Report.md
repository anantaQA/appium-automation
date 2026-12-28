# Collaboration, negotiation and payment: test report

**Date:** 28 Dec 2026 · **App:** Social Hike 1.0.0 (Android emulator, 1080×2400)
**Accounts:** Brand "Dravix" (demo02) and influencer "Ananta" (demo01)
**Payment:** Razorpay sandbox. No real money was used.
**Evidence:** screenshots in `docs/test-evidence/18-collab-negotiation-payment/`, listed by number

## Summary
The main flow works from offer to approval. The final "Paid out" step was still pending when testing ended.
Six bugs were found.

| ID | Severity | Bug | Who is affected |
|---|---|---|---|
| CP-1 | High | Fake delivery link is accepted and sent to the brand | Brand |
| CP-2 | Medium | Cancelled payment shows "Payment is being confirmed" | Brand |
| CP-3 | Medium | Home shows held and disputed money as "on its way" | Influencer |
| CP-4 | Medium | Brand cannot set revisions, so the deal has 0 | Brand |
| CP-5 | Medium | Open-request limit is shown only after the full form is filled in | Brand |
| CP-6 | Low | Wrong wording when it is your own turn | Both |

## Bugs

### CP-1 · High · Fake delivery link is accepted and sent to the brand
**Steps**
1. As the influencer, open a paid deal and tap **Start work**.
2. Tap the deliverable, type `abc` in **Preview link**, and tap **Save**.
3. Tap **I've delivered everything / Send for review**, then **Send**.
4. Log in as the brand, open the deal, and tap **Preview**.

**Actual:** `abc` is saved as `https://abc/` with a green tick. The deal moves to "Work sent" and the 10-day review period starts. The brand sees "Ready for review", but Preview opens "This site can't be reached".
**Expected:** An error such as "Enter a valid link". The work cannot be sent.

**What the user faces:** The brand has paid but gets no work. With 0 revisions it cannot ask for changes, so it must open a dispute. The app says that if the brand does not respond within 10 days, the creator can be paid without approval.
**Why it is serious:** A creator could be paid for work that was never delivered. An honest creator who mistypes a link has the same problem, because work cannot be edited during review.
**Likely cause:** The app adds `https://` to any text and does not check for a real domain. The server also accepts it.
**Suggested fix:** Validate the link in the app and on the server, and require a domain such as `example.com`.
**Evidence:** 14 (saved link), 19, 20 (sent), 21 (brand's view), 22 (dead page)

### CP-2 · Medium · Cancelled payment shows "Payment is being confirmed"
**Steps**
1. As the brand, open an accepted deal, tick the box, and tap **Pay**.
2. When Razorpay opens, press **Back** without choosing a payment method.
3. Look at the deal, then close and reopen the app.

**Actual:** The deal says "Payment is being confirmed" and "Payment pending". It still said so after an app restart about a minute later.
**Expected:** "Payment cancelled. You have not been charged.", and the status returns to waiting for payment.

**What the user faces:** The brand may think money was taken and wait for a confirmation that will not come, or worry about paying twice because the Pay button is still there.
**Why it matters:** The deal can stall, and wrong payment messages lead to support requests and lost trust. Paying again does work, so the deal is not blocked.
**Likely cause:** The status changes to pending when checkout opens and is not reset when checkout is closed.
**Suggested fix:** Reset the status when Razorpay reports that checkout was cancelled.
**Evidence:** 23, 24

### CP-3 · Medium · Home shows held and disputed money as "on its way"
**Steps**
1. As the influencer, have one approved deal, one paid but unfinished deal, and one disputed deal.
2. Read the amount in **Earnings & payouts** on Home.
3. Open **Earnings & payouts** and compare.

**Actual:** Home says "₹32,088.73 on its way". The Earnings page says ₹5,232 is on its way and ₹26,856.73 is "Held for work". The held amount includes ₹696.73 from a disputed deal.
**Expected:** Home shows only ₹5,232 as on its way, with held money listed separately.

**What the user faces:** The influencer expects about ₹32,000 soon, but only ₹5,232 has been approved.
**Why it matters:** The amount shown is about six times too high, and some of it may never be paid.
**Likely cause:** Home adds "Held for work" and "On its way" together (26,856.73 + 5,232 = 32,088.73).
**Suggested fix:** Use the same "On its way" value on both screens.
**Evidence:** 25 (Home), 26 (Earnings, cropped to remove bank details)

### CP-4 · Medium · Brand cannot set revisions, so the deal has 0
**Steps**
1. As the brand, write "Includes 1 revision" in the offer note. The request form has no revisions field.
2. Agree a price, accept and pay.
3. Open the delivered work.

**Actual:** Payment says "Includes 0 revisions" and review says "No change requests left in this deal". The influencer's counteroffer note also replaces the brand's note on the deal card.
**Expected:** A revisions field in the request and counteroffer forms, carried through to payment and review.

**What the user faces:** If the work needs a small fix, the brand can only approve it as it is or open a dispute.
**Why it matters:** Small corrections turn into disputes, which put the deal on hold.
**Suggested fix:** Add the field and show the number clearly before the offer is accepted.
**Evidence:** 02, 05, 08, 17

### CP-5 · Medium · Open-request limit is shown only after the full form is filled in
**Steps**
1. As the brand, have an open request with a creator.
2. Open that creator's profile and tap **Request collaboration**.
3. Fill in the whole form and tap **Send request**.

**Actual:** "You already have an open request with this account" appears only at the end, with no link to that deal.
**Expected:** The profile shows **View open request** instead of the form.

**What the user faces:** The brand fills in the form for nothing and has to find the old deal itself.
**Suggested fix:** Check for an open request before showing the form.
**Evidence:** 01

### CP-6 · Low · Wrong wording when it is your own turn
**Steps**
1. As the influencer, open an offer that is waiting for your answer.

**Actual:** The badge says "Your turn", but the text says "Waiting for the creator to answer". The brand sees "Waiting for the brand to answer" on its own turn.
**Expected:** "Waiting for your answer".

**What the user faces:** They may think the other side has to act, and leave the deal waiting.
**Evidence:** 03

## What works
| Step | Evidence |
|---|---|
| Brand sends a new request | |
| Influencer sees Accept, Counter and Decline | 03 |
| Counteroffer with no price is blocked; ₹6,000 counteroffer is sent | 04, 05 |
| Brand is notified and accepts | 06, 08 |
| Fees add up: 6,000 − 600 − 108 − 60 = 5,232 | 08 |
| Declined payment shows a clear message and can be retried | 10 |
| Successful payment is confirmed within seconds | 11 |
| Influencer is notified of acceptance and payment | 12 |
| Brand reviews and approves work | 17, 18 |

## Suggested improvements
- Set a minimum price or show a warning. A ₹1 offer was accepted for a creator listed "from ₹599".
- Show the amount in the "Accept this offer?" dialog. It only says "the listed price" (07).
- Add "Offer accepted", "Paid" and "Work approved" entries to the deal chat. Only offers appear there now (18).
- Check whether UPI should be offered. The sandbox showed cards, EMI, netbanking, wallet and pay later only.
- Warn when the main platform and the deliverable differ. One deal says YouTube but asks for an Instagram post (02).

## Still to check
- **Payment without approval:** the ₹1 deal "QA fake link test" was left unapproved. Its review deadline is 7 Jan 2027, 3:29 PM. Check then whether the creator is paid for the fake link.
- **Final payout:** the ₹6,000 deal was approved at 3:11 PM and the payout was still "on its way" at 3:24 PM.
- **Not tested:** card payment and OTP, brand counteroffer, decline, withdraw, disputes, ratings and iOS.
