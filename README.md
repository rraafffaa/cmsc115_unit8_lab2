# CMSC 115 – Unit 8 Lab 2: AI, JUnit, and Git

**GitHub Repository URL:** https://github.com/rraafffaa/cmsc115_unit8_lab2

**Student Name:** Rafeal Girma

---

## Iteration 1
- **What the AI code does:** Because the prompt only gave the method name and signature, the AI had to guess what "findResult" should do. It wrote a loop that adds up every value in the array and returns the sum.
- **Which tests passed or failed:** 1 of 6 passed. Only `singleElement` passed (the sum of one number is that number). `largestInMixedArray`, `largestAtEnd`, `allNegativeNumbers`, `duplicateLargest`, and `emptyArrayReturnsMinValue` failed. For example, `{3, 9, 2, 7}` returned 21 instead of 9, and the empty array returned 0 instead of `Integer.MIN_VALUE`.
- **What surprised you:** The AI produced clean code that compiles and looks reasonable, but it solved a completely different problem. It did not ask what "result" meant; it just picked something. One test even passed by coincidence, which shows a passing test does not prove the code is correct.
- **Commit message used:** Iteration 1: AI-generated implementation

## Iteration 2
- **What changed:** The prompt now said exactly what the method should do (return the largest integer). The AI replaced the sum loop with a loop that starts with `max = values[0]` and updates `max` whenever it finds a bigger value.
- **What improved:** 5 of 6 tests now pass: `largestInMixedArray`, `largestAtEnd`, `allNegativeNumbers`, `singleElement`, and `duplicateLargest`. Starting from `values[0]` instead of 0 means arrays of all negative numbers work correctly.
- **What still failed and why:** `emptyArrayReturnsMinValue` failed with `ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0`. The code reads `values[0]` before checking whether the array has any elements, so an empty array crashes. The prompt never mentioned empty arrays, so the AI did not handle that case.
- **Commit message used:** Iteration 2: largest value implementation

## Iteration 3
- **Final behavior of the program:** `findResult` returns the largest integer in the array. It works for positive numbers, negative numbers, a single element, and duplicate maximums. If the array is empty, it returns `Integer.MIN_VALUE` instead of crashing. All 6 JUnit tests pass.
- **What was fixed:** Added a check at the start of the method: `if (values.length == 0) return Integer.MIN_VALUE;`. This runs before `values[0]` is accessed, so the empty array no longer causes an `ArrayIndexOutOfBoundsException`.
- **What you learned:** AI only solves the problem you actually describe. Each time the prompt got more specific (what to compute, then how to handle the empty case), the code got closer to correct. Edge cases like empty arrays have to be stated explicitly or caught by tests.
- **Commit message used:** Iteration 3: final version passing all tests

## Final Reflection
1. How did writing a vague prompt versus a specific prompt affect the AI-generated code?

   The vague prompt only gave a method name, so the AI guessed and wrote a sum instead of finding the largest value, and only 1 of 6 tests passed. The specific prompt ("return the largest integer") produced the right logic and 5 of 6 tests passed. Adding the empty-array requirement in the third prompt fixed the last test. The more precise the prompt, the more useful the code.

2. How did the JUnit tests help you judge whether the AI code was correct?

   The tests defined what "correct" meant before any code was written. Instead of judging the AI code by how it looked, I could run the tests and see exactly which inputs failed and what values were expected. The failure messages, like "expected: <9> but was: <21>" and the `ArrayIndexOutOfBoundsException`, pointed directly to what needed to change.

3. Why is it important to review and test AI-generated code instead of trusting it as-is?

   All three versions of the AI code compiled and looked reasonable, but the first one solved the wrong problem and the second one crashed on an empty array. The AI does not know the full requirements unless you give them, and it does not warn you about edge cases it skipped. Without testing, I would have submitted code that seemed fine but was wrong.

4. How did Git commits help you track your progress across iterations?

   Each commit saved one iteration, so the GitHub history shows how the code changed from the sum version, to the largest-value version, to the final version. I can compare any two commits to see exactly what changed, and if a new AI version made things worse, I could go back to the previous one.
