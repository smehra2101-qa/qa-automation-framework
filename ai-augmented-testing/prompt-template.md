# Prompt Used

I gave the AI assistant the user story (`user-story.md`) plus this instruction:

---

> You are a QA test design assistant. Based on the attached user story and
> acceptance criteria, generate a list of test case scenarios — NOT code yet,
> just plain-English test case titles and a one-line description of what each
> one verifies.
>
> Cover:
> - Happy path
> - Negative/validation cases
> - Edge cases
> - Boundary conditions
>
> Group them by category (Cart, Checkout Form Validation, Order Summary, Cancel Flow).
> Do not write test code — I will review and implement the ones I choose myself.

---

## Why this prompt is structured this way

- **Asks for scenarios, not code** — keeps the AI in a "thinking partner" role rather
  than a code-generation black box I'd have to reverse-engineer to understand
- **Explicitly requests negative/edge cases** — AI defaults to happy-path scenarios
  unless prompted otherwise
- **Grouped output** — makes it easy to review category by category and spot gaps
