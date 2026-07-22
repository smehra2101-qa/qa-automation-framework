# AI-Augmented Test Case Generation

A small, documented experiment showing how I use an LLM (agentic AI assistant) as a
**test design accelerator** — not a replacement for tester judgment.

## Why this folder exists

Agentic/AI-assisted testing is becoming standard in QA workflows (test case generation
from requirements, self-healing locators, risk-based test selection, etc.). Rather than
just listing "AI-aware" as a resume buzzword, this folder documents an actual workflow
I use and the reasoning behind it.

## The process I follow

1. **Input** — Start with a plain-English user story or requirement
   (`user-story.md`)
2. **Prompt** — Feed it to an AI assistant with a structured prompt asking for
   test scenarios, not finished code (`prompt-template.md`)
3. **Raw AI output** — Save the AI's draft test case list, unedited
   (`ai-generated-draft.md`)
4. **Human review** — I review the draft for:
   - Missing edge cases the AI didn't think of (AI tends to miss business-context edge cases)
   - Duplicate or low-value cases
   - Incorrect assumptions about the app's actual behavior
5. **Final implementation** — I turn the *reviewed and corrected* scenarios into
   real, runnable test code — see `../src/test/java/tests/CheckoutTest.java`

## Why the review step matters

AI-generated test cases are a starting point, not a finished product. In my review of
the draft below, I:
- Added a case the AI missed (removing an item from the cart mid-checkout)
- Removed a duplicate scenario
- Corrected an assumption the AI made about error messaging that didn't match the
  actual app behavior

This is the part of the workflow that actually matters in an interview — being able to
explain *what* the AI got wrong and *why* shows real test design skill, not just
prompt-typing.

## Files in this folder

| File | Purpose |
|---|---|
| `user-story.md` | The input requirement |
| `prompt-template.md` | The exact prompt used |
| `ai-generated-draft.md` | Raw, unedited AI output |
| `review-notes.md` | What I changed and why |

The final, working test code lives in `../src/test/java/tests/CheckoutTest.java`.
