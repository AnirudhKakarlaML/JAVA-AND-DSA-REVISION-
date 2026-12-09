# Time & Space Complexity — Notes

Typed from my handwritten notes ([TimeComplexity_HandwrittenNotes.pdf](TimeComplexity_HandwrittenNotes.pdf)), with small corrections marked **✏️**.

---

## 1. Time complexity ≠ time taken

- When I run code, it (and the input) goes to a machine/server and the output comes back. The **time taken** depends on the machine, the network and other load, so **I can't judge code by the time it takes**.
- What actually matters: as the **input size grows**, the program takes longer. **Time complexity = the rate at which the running time grows as the input size grows.**

✏️ In my notes I wrote the rate as (I₂ − I₁) / (T₂ − T₁). It's the other way round — time change per input change: **(T₂ − T₁) / (I₂ − I₁)**. In practice we don't measure it; we **count operations** and express it with **Big-O**.

## 2. Counting operations

```java
for (int i = 1; i <= 5; i++) {   // each iteration: 1 check (i <= 5), 1 print, 1 increment (i++)
    System.out.println(i);
}
```
3 operations × 5 iterations = 15 operations → O(15).
✏️ 15 is a constant (it doesn't depend on any input), so this is written as **O(1)**.

```java
for (int i = 1; i <= n; i++) { ... }   // 3 ops every iteration, n iterations
```
→ 3 × n → O(3n) → drop the constant → **O(n)**.

## 3. Rules for time complexity

1. **Always take the worst case.**
2. **Drop constants.**
3. **Drop lower-order terms** — for large n they don't matter.

Example: O(5n³ + 3n + 8) with n = 1000 → 5 × 10⁹ + (3 × 10³ + 8). The 3×10³ + 8 part is tiny compared to 5×10⁹, so it won't matter → O(5n³) → **O(n³)**.

### Worst case example — grades

| Marks | Grade |
|---|---|
| ≥ 90 | A |
| ≥ 70 | B |
| ≥ 50 | C |
| ≥ 35 | D |
| < 35 | Fail |

```java
if (marks >= 90) System.out.println("A");
else if (marks >= 70) System.out.println("B");
else if (marks >= 50) System.out.println("C");
else if (marks >= 35) System.out.println("D");
else System.out.println("Fail");
```
Best case: marks = 95 → 1 check. **Worst case: a fail → all 4 checks + print ≈ 5 operations.** We report the worst case. (It's still a constant → O(1).)

## 4. The three notations

| Notation | Meaning (as taught) |
|---|---|
| **Big-O (O)** | Worst case — upper bound |
| **Theta (Θ)** | Average case — tight bound |
| **Omega (Ω)** | Best case — lower bound |

In DSA and interviews we almost always talk about **Big-O (worst case)**.

✏️ Strictly speaking, O / Θ / Ω are *bounds* (upper / tight / lower), not "cases" — but for interviews the mapping above is what's expected.

## 5. Nested loops

```java
for (int i = 1; i <= n; i++) {       // n times
    for (int j = 1; j <= n; j++) {   // n times for EACH i
        // work
    }
}
```
For n = 3: i = 1 → j = {1, 2, 3}, i = 2 → j = {1, 2, 3}, i = 3 → j = {1, 2, 3} → 3² = 9.
**n × n = n² operations → O(n²).**

### Inner loop depends on i

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        // work
    }
}
```
```
i = 1 → 1
i = 2 → 1 2
i = 3 → 1 2 3
i = 4 → 1 2 3 4
i = 5 → 1 2 3 4 5
```
Total = 1 + 2 + 3 + … + n = **n(n + 1) / 2** = (n² + n) / 2 → drop lower terms and constants → O(n²/2) → **O(n²)**.

(Same shape as the right-triangle patterns in [Patterns.java](../02-logic-and-patterns/Patterns.java).)

## 6. Space complexity

**Space complexity = Auxiliary space + Input space**

| Part | Meaning |
|---|---|
| **Auxiliary space** | Extra space **my code** uses (variables, new arrays, etc.) |
| **Input space** | Space used to store the input the user gives |

When we say "space complexity" in DSA we usually mean the **auxiliary space**.

```java
int sum(int a, int b) {
    int c = a + b;   // one extra variable
    return c;
}
```
→ only one extra variable → **O(1)** space.

**Don't modify the input to save space.** Reusing the input array may look like it saves memory, but the caller may still need the original data, and interviewers don't count it as a real saving.

## Quick reference

| Code shape | Time |
|---|---|
| Fixed number of steps | O(1) |
| Single loop 1..n | O(n) |
| Two nested loops 1..n | O(n²) |
| Inner loop 1..i | O(n²) |
| Three nested loops | O(n³) |
