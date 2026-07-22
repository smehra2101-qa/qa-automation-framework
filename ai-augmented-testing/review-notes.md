# Review Notes — What I Changed and Why

Reviewing the AI's draft against my own knowledge of the app and general QA practice:

## ✅ Kept as-is
- #1, #2, #3 (Cart) — solid, standard coverage
- #6, #7, #8 (individual required-field validation) — good, kept separate rather than
  merged, since each should map to its own assertion
- #11, #12, #13 (Order Summary math) — correct and necessary financial checks

## ✏️ Corrected
- **#9** ("error shown when all fields empty") — On Sauce Demo, submitting with all
  fields empty only shows the error for the **first** empty field (First Name),
  not all three at once. The AI assumed a multi-field error display that the
  app doesn't actually have. Rewrote this case to verify the *first-field* error
  behavior instead.

## ❌ Removed
- **#10** ("accepts valid alphanumeric postal codes") — Low value for this app;
  Sauce Demo's postal code field has no format validation at all, so this test
  wouldn't actually verify anything meaningful. Cut to avoid a low-signal test.

## ➕ Added (AI missed these)
- **Remove item from cart *during* checkout, not just from the cart page** —
  the AI's #4 only covered removal from the cart page. I added a case for
  removing an item after checkout has started, to confirm the summary updates
  correctly.
- **Verify checkout button is disabled/inaccessible with an empty cart** —
  an edge case the AI didn't generate at all; worth covering since it's a
  real path a user could hit.

## Final scenario count
16 AI-suggested → 15 kept/corrected → 17 final (after additions)

These final scenarios were implemented as runnable tests in
`../src/test/java/tests/CheckoutTest.java`.
