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
- **What changed:**
- **What improved:**
- **What still failed and why:**
- **Commit message used:**

## Iteration 3
- **Final behavior of the program:**
- **What was fixed:**
- **What you learned:**
- **Commit message used:**

## Final Reflection
1. How did writing a vague prompt versus a specific prompt affect the AI-generated code?

2. How did the JUnit tests help you judge whether the AI code was correct?

3. Why is it important to review and test AI-generated code instead of trusting it as-is?

4. How did Git commits help you track your progress across iterations?

