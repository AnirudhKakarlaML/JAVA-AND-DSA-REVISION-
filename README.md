# Java & DSA Revision

My Java fundamentals and Data Structures & Algorithms practice (LeetCode + GeeksforGeeks), written in Java, as part of my software engineering and AI/ML placement preparation.

**LeetCode problems solved here:** 51 (Arrays 29 · Strings 13 · Matrix 9) · **GeeksforGeeks:** 1 · **Current topic:** DSA reset — TUF foundation sprint (Basic hashing in progress) · **Last updated:** 19 Dec 2026

> **DSA reset (from 7 Dec 2026):** after a ~3-month gap I'm resetting, not starting fresh — re-building from basics with the TUF sheet in Java (foundation plan in 10 days, 7–16 Dec 2026), in [`07-dsa-reset-tuf/`](#07--dsa-reset--tuf-foundation-sprint). Target: full DSA syllabus by Sept 2027.

> Main track is in Java. A separate [College Coursework · DSA in C](#college-coursework--dsa-in-c) section holds my university lab work — same concepts, different language, kept outside the main track.

---

## Repository structure

```text
JAVA-AND-DSA-REVISION-/
├── 01-java-basics/          Variables, operators, conditionals, loops, patterns, functions
├── 02-arrays/               Array basics, second largest, pairs, subarrays, prefix sum, max subarray, two pointers, sliding window (fixed + variable size)
├── 03-searching-sorting/    Binary search, bubble, selection and insertion sort
├── 04-2d-arrays/            Matrix input/output, spiral traversal, diagonal sum, row sums
├── 05-revision/             Revision files where I re-solve older concepts
├── 06-strings/              String methods, comparison, substring, StringBuilder, palindromes, compression
├── 07-dsa-reset-tuf/        DSA reset with the TUF sheet, one folder per topic
│   ├── 01-java-basics/          Data types, operators, strings, arrays, loops, try-catch, OOP basics
│   ├── 02-logic-and-patterns/   Star & number patterns
│   ├── 03-time-complexity-and-collections/  Big-O notes, Java Collections
│   ├── 05-basic-arrays/         Basic array problems
│   └── 06-basic-hashing/        Frequency counting with hashing
├── leetcode/
│   ├── arrays/
│   ├── strings/
│   └── matrix/
├── geeksforgeeks/
│   └── strings/
└── college-dsa-in-c/        (Not main track) College DSA lab work in C: stack & queue (array + linked list)
```

LeetCode files are named `LC<number>_<ProblemName>.java`, with the number padded to 4 digits, so they sort in order. GeeksforGeeks files end in `GFG`.

---

## 01 · Java Basics

| File | Topic |
|---|---|
| [VariablesAndDatatypes.java](01-java-basics/VariablesAndDatatypes.java) | Variables, data types, input/output |
| [Operators.java](01-java-basics/Operators.java) | Arithmetic, relational, logical operators |
| [ConditionalStatements.java](01-java-basics/ConditionalStatements.java) | if / else-if / switch |
| [Loops.java](01-java-basics/Loops.java) | for, while, do-while |
| [AlphabetPattern.java](01-java-basics/AlphabetPattern.java) | Alphabet pattern printing |
| [Functions_GcdLcm.java](01-java-basics/Functions_GcdLcm.java) | Functions: GCD, and LCM using GCD as a helper |
| [Functions_CountDigitsEvenOdd.java](01-java-basics/Functions_CountDigitsEvenOdd.java) | Functions: count digits, even/odd, GCD |
| [BinomialCoefficient.java](01-java-basics/BinomialCoefficient.java) | Binomial coefficient using factorial |

## 02 · Arrays

| File | Topic |
|---|---|
| [ArrayBasics_LinearBinarySearch.java](02-arrays/ArrayBasics_LinearBinarySearch.java) | Arrays as function arguments, linear search, largest element, binary search |
| [SecondLargestAndIsSorted.java](02-arrays/SecondLargestAndIsSorted.java) | Second largest element; check if array is sorted |
| [SecondLargest.java](02-arrays/SecondLargest.java) | Second largest element |
| [PairsInArray.java](02-arrays/PairsInArray.java) | Printing all pairs |
| [BinarySearchReversePairsSubarrays.java](02-arrays/BinarySearchReversePairsSubarrays.java) | Binary search, two-pointer reverse, pairs, subarrays |
| [PrefixSum.java](02-arrays/PrefixSum.java) | Prefix sum array |
| [KadanesAlgorithm.java](02-arrays/KadanesAlgorithm.java) | Kadane's algorithm for max subarray sum |
| [MaxSubarraySum_BruteForceAndPrefix.java](02-arrays/MaxSubarraySum_BruteForceAndPrefix.java) | Max subarray sum: brute force, then prefix sum |
| [TwoPointers.java](02-arrays/TwoPointers.java) | Two-pointer technique: reverse an array in place |
| [SlidingWindow.java](02-arrays/SlidingWindow.java) | Sliding window: max sum of a subarray of size k |
| [SlidingWindow_LeftRightPointers.java](02-arrays/SlidingWindow_LeftRightPointers.java) | Sliding window with left/right pointers: max sum of a subarray of size k |
| [SlidingWindow_LongestSubarraySumAtMostK.java](02-arrays/SlidingWindow_LongestSubarraySumAtMostK.java) | Variable-size sliding window: longest subarray with sum ≤ k |

## 03 · Searching & Sorting

| File | Topic |
|---|---|
| [BinarySearch.java](03-searching-sorting/BinarySearch.java) | Binary search |
| [BubbleSort.java](03-searching-sorting/BubbleSort.java) | Bubble sort |
| [SelectionSort.java](03-searching-sorting/SelectionSort.java) | Selection sort |
| [BubbleAndSelectionSort.java](03-searching-sorting/BubbleAndSelectionSort.java) | Bubble and selection sort together |
| [BubbleAndSelectionSort_Practice.java](03-searching-sorting/BubbleAndSelectionSort_Practice.java) | Bubble and selection sort, practice rewrite |
| [InsertionSort.java](03-searching-sorting/InsertionSort.java) | Insertion sort |

## 04 · 2D Arrays

| File | Topic |
|---|---|
| [TwoDimensionalArrays.java](04-2d-arrays/TwoDimensionalArrays.java) | Reading and printing a matrix |
| [SpiralMatrix.java](04-2d-arrays/SpiralMatrix.java) | Spiral order traversal |
| [DiagonalSum.java](04-2d-arrays/DiagonalSum.java) | Primary + secondary diagonal sum |
| [RowSums.java](04-2d-arrays/RowSums.java) | Sum of each row into a list |

## 05 · Revision

| File | Topic |
|---|---|
| [Revision01_SearchAndReverse.java](05-revision/Revision01_SearchAndReverse.java) | Linear/binary search, two-pointer reverse |
| [Revision02_ReverseAndPairs.java](05-revision/Revision02_ReverseAndPairs.java) | Reverse array, pairs |
| [Revision03_MaxSubarrayBruteForce.java](05-revision/Revision03_MaxSubarrayBruteForce.java) | Max subarray (brute force) |
| [Revision04_KadaneAndPrefixSum.java](05-revision/Revision04_KadaneAndPrefixSum.java) | Max subarray: prefix sum and Kadane's algorithm |
| [Revision05_SubarraysAndMaxSum.java](05-revision/Revision05_SubarraysAndMaxSum.java) | Printing subarrays; max subarray sum O(n³) → O(n²) → Kadane |

## 06 · Strings

| File | Topic |
|---|---|
| [StringBasics.java](06-strings/StringBasics.java) | length, charAt, common methods, `equals` vs `==`, StringBuilder reverse, palindrome |
| [Strings.java](06-strings/Strings.java) | Lecture notes: string creation, immutability, length, concatenation, charAt |
| [PalindromeCheck.java](06-strings/PalindromeCheck.java) | Palindrome check by building the reversed string (own version) |
| [OptimizedpalindromeCheck.java](06-strings/OptimizedpalindromeCheck.java) | Palindrome check with two pointers, O(n) time, O(1) space |
| [ShortestPath.java](06-strings/ShortestPath.java) | Shortest (straight-line) distance from a direction string of N/S/E/W moves |
| [Substring.java](06-strings/Substring.java) | Substring by building char by char vs `substring()` |
| [StringComparision.java](06-strings/StringComparision.java) | Comparing strings: why `==` fails, `equals()` for content |
| [LargestString.java](06-strings/LargestString.java) | Lexicographically largest string in an array with `compareTo()` |
| [Stringbuilderpractice.java](06-strings/Stringbuilderpractice.java) | StringBuilder: appending a–z |
| [ConvertToupperCase.java](06-strings/ConvertToupperCase.java) | Capitalize the first letter of each word with StringBuilder |
| [CompressString.java](06-strings/CompressString.java) | String compression: `aabbcc` → `a2b2c2` |
| [Splitfunction.java](06-strings/Splitfunction.java) | `split(" ")`: breaking a sentence into words |

## 07 · DSA Reset · TUF Foundation Sprint

Foundation plan to restart after a 3-month gap: **10 days (7–16 Dec 2026), any order**. One folder per topic; folders are added as I start each topic.

| # | Topic | Required | Status | Finished |
|---|---|---|---|---|
| 01 | Java language basics + OOP | Learn Java | ✅ Done | 7 Dec |
| 02 | Logic building + patterns | Logic (easy/medium) + Patterns 1, 2, 3, 4, 5, 7, 8, 11, 13, 21 | ✅ Done | 9 Dec |
| 03 | Time complexity + Java Collections | Theory; ArrayList, HashMap, HashSet, LinkedList, ArrayDeque, PriorityQueue, sorting | 🟡 Time complexity done, Collections left | |
| 04 | Basic maths | 7 problems | ⬜ | |
| 05 | Basic arrays | 4 problems | ✅ Done | 9 Dec |
| 06 | Basic hashing | 3 problems | 🟡 2/3 (Highest + second highest occurring done) | |
| 07 | Basic strings | 7 problems | ⬜ | |
| 08 | Basic recursion | Theory + 7 problems | ⬜ | |

### 01 · Java basics

| File | Topic |
|---|---|
| [JavaBasicsAndOOP.java](07-dsa-reset-tuf/01-java-basics/JavaBasicsAndOOP.java) | Data types with ranges, operators (pre/post increment, ternary), strings & immutability, type casting, `final`, 1D/2D arrays, if-else, largest of three, switch, loops, try-catch-finally; OOP: static vs instance methods, objects, methods, default & parameterized constructors, encapsulation, inheritance, polymorphism (overriding), abstraction |

### 02 · Logic building & patterns

| File | Topic |
|---|---|
| [Patterns.java](07-dsa-reset-tuf/02-logic-and-patterns/Patterns.java) | Patterns 1–9 and 12: square, right triangles (stars, column numbers, row numbers), inverted triangles, star pyramid, inverted pyramid (1-based + 0-based), diamond, number crown (built from its two halves); each with output and row formulas |

### 03 · Time complexity & Java Collections

| File | Topic |
|---|---|
| [TimeComplexity.md](07-dsa-reset-tuf/03-time-complexity-and-collections/TimeComplexity.md) | Time ≠ time taken, counting operations, rules (worst case, drop constants & lower terms), Big-O / Θ / Ω, nested loops, n(n+1)/2, space complexity (auxiliary + input) |
| [TimeComplexity_HandwrittenNotes.pdf](07-dsa-reset-tuf/03-time-complexity-and-collections/TimeComplexity_HandwrittenNotes.pdf) | My handwritten lecture notes |

### 05 · Basic arrays

| File | Topic |
|---|---|
| [BasicArrays.java](07-dsa-reset-tuf/05-basic-arrays/BasicArrays.java) | Sum of array elements, count odd numbers, reverse an array in place (two pointers), check if array is sorted; all O(n) time, O(1) space |

### 06 · Basic hashing

| File | Topic |
|---|---|
| [Hashing.java](07-dsa-reset-tuf/06-basic-hashing/Hashing.java) | Frequency queries: brute force O(q·n) vs array hashing (pre-compute + fetch) O(n + q); limits of array hashing (negatives, huge values → HashMap) |
| [CharHashingAndHashMap.java](07-dsa-reset-tuf/06-basic-hashing/CharHashingAndHashMap.java) | Character hashing (256 ASCII, a–z with `ch - 'a'`), frequency counting with `HashMap`, **Highest occurring element** and **Second highest occurring element** (tie → smallest, none → -1) |

---

## LeetCode

### Arrays

| # | Problem | File |
|---|---|---|
| 1 | Two Sum | [Brute force O(n²)](leetcode/arrays/LC0001_TwoSum.java) · [HashMap O(n)](leetcode/arrays/LC0001_Twosum_HashMap.java) |
| 26 | Remove Duplicates from Sorted Array | [LC0026](leetcode/arrays/LC0026_RemoveDuplicatesFromSortedArray.java) |
| 27 | Remove Element | [LC0027](leetcode/arrays/LC0027_RemoveElement.java) |
| 35 | Search Insert Position | [LC0035](leetcode/arrays/LC0035_SearchInsertPosition.java) |
| 42 | Trapping Rain Water | [LC0042](leetcode/arrays/LC0042_TrappingRainWater.java) |
| 53 | Maximum Subarray (Kadane's) | [LC0053](leetcode/arrays/LC0053_MaximumSubarray.java) |
| 75 | Sort Colors | [LC0075](leetcode/arrays/LC0075_SortColors.java) |
| 88 | Merge Sorted Array | [LC0088](leetcode/arrays/LC0088_MergeSortedArray.java) |
| 121 | Best Time to Buy and Sell Stock | [LC0121](leetcode/arrays/LC0121_BestTimeToBuyAndSellStock.java) |
| 153 | Find Minimum in Rotated Sorted Array | [LC0153](leetcode/arrays/LC0153_FindMinimumInRotatedSortedArray.java) |
| 169 | Majority Element | [LC0169](leetcode/arrays/LC0169_MajorityElement.java) |
| 217 | Contains Duplicate | [Sorting O(n log n)](leetcode/arrays/LC0217_ContainsDuplicate.java) · [HashMap O(n)](leetcode/arrays/LC0217_ContainsDuplicate_HashMap.java) |
| 283 | Move Zeroes | [LC0283](leetcode/arrays/LC0283_MoveZeroes.java) |
| 485 | Max Consecutive Ones | [LC0485](leetcode/arrays/LC0485_MaxConsecutiveOnes.java) |
| 561 | Array Partition | [LC0561](leetcode/arrays/LC0561_ArrayPartition.java) |
| 628 | Maximum Product of Three Numbers | [LC0628](leetcode/arrays/LC0628_MaximumProductOfThreeNumbers.java) |
| 643 | Maximum Average Subarray I (sliding window) | [LC0643](leetcode/arrays/LC0643_MaximumAverageSubarrayI.java) |
| 905 | Sort Array By Parity | [LC0905](leetcode/arrays/LC0905_SortArrayByParity.java) |
| 1295 | Find Numbers with Even Number of Digits | [LC1295](leetcode/arrays/LC1295_FindNumbersWithEvenNumberOfDigits.java) |
| 1431 | Kids With the Greatest Number of Candies | [LC1431](leetcode/arrays/LC1431_KidsWithGreatestNumberOfCandies.java) |
| 1470 | Shuffle the Array | [LC1470](leetcode/arrays/LC1470_ShuffleTheArray.java) |
| 1480 | Running Sum of 1d Array | [LC1480](leetcode/arrays/LC1480_RunningSumOf1dArray.java) |
| 1512 | Number of Good Pairs | [LC1512](leetcode/arrays/LC1512_NumberOfGoodPairs.java) |
| 1913 | Maximum Product Difference Between Two Pairs | [LC1913](leetcode/arrays/LC1913_MaximumProductDifferenceBetweenTwoPairs.java) |
| 1920 | Build Array from Permutation | [LC1920](leetcode/arrays/LC1920_BuildArrayFromPermutation.java) |
| 1929 | Concatenation of Array | [LC1929](leetcode/arrays/LC1929_ConcatenationOfArray.java) |
| 1991 | Find the Middle Index in Array (pivot index) | [LC1991](leetcode/arrays/LC1991_FindTheMiddleIndexInArray.java) |
| 2460 | Apply Operations to an Array | [LC2460](leetcode/arrays/LC2460_ApplyOperationsToAnArray.java) |
| 2574 | Left and Right Sum Differences | [LC2574](leetcode/arrays/LC2574_LeftAndRightSumDifferences.java) |

### Strings

| # | Problem | File |
|---|---|---|
| 344 | Reverse String | [LC0344](leetcode/strings/LC0344_ReverseString.java) |
| 709 | To Lower Case | [LC0709](leetcode/strings/LC0709_ToLowerCase.java) |
| 771 | Jewels and Stones | [LC0771](leetcode/strings/LC0771_JewelsAndStones.java) |
| 1108 | Defanging an IP Address | [LC1108](leetcode/strings/LC1108_DefangingAnIPAddress.java) |
| 1662 | Check If Two String Arrays are Equivalent | [String concat](leetcode/strings/LC1662_CheckIfTwoStringArraysAreEquivalent.java) · [StringBuilder](leetcode/strings/LC1662_CheckIfTwoStringArraysAreEquivalent_StringBuilder.java) |
| 1678 | Goal Parser Interpretation | [LC1678](leetcode/strings/LC1678_GoalParserInterpretation.java) |
| 1704 | Determine if String Halves Are Alike | [LC1704](leetcode/strings/LC1704_DetermineIfStringHalvesAreAlike.java) |
| 1768 | Merge Strings Alternately | [LC1768](leetcode/strings/LC1768_MergeStringsAlternately.java) |
| 1816 | Truncate Sentence | [LC1816](leetcode/strings/LC1816_TruncateSentence.java) |
| 2000 | Reverse Prefix of Word | [LC2000](leetcode/strings/LC2000_ReversePrefixOfWord.java) |
| 2011 | Final Value of Variable After Performing Operations | [LC2011](leetcode/strings/LC2011_FinalValueOfVariableAfterPerformingOperations.java) |
| 2114 | Maximum Number of Words Found in Sentences | [LC2114](leetcode/strings/LC2114_MaximumNumberOfWordsFoundInSentences.java) |
| 3110 | Score of a String | [LC3110](leetcode/strings/LC3110_ScoreOfAString.java) |

### Matrix

| # | Problem | File |
|---|---|---|
| 59 | Spiral Matrix II | [LC0059](leetcode/matrix/LC0059_SpiralMatrixII.java) |
| 766 | Toeplitz Matrix | [LC0766](leetcode/matrix/LC0766_ToeplitzMatrix.java) |
| 832 | Flipping an Image | [LC0832](leetcode/matrix/LC0832_FlippingAnImage.java) |
| 867 | Transpose Matrix | [LC0867](leetcode/matrix/LC0867_TransposeMatrix.java) |
| 1351 | Count Negative Numbers in a Sorted Matrix | [LC1351](leetcode/matrix/LC1351_CountNegativeNumbersInSortedMatrix.java) |
| 1672 | Richest Customer Wealth | [LC1672](leetcode/matrix/LC1672_RichestCustomerWealth.java) |
| 2022 | Convert 1D Array Into 2D Array | [LC2022](leetcode/matrix/LC2022_Convert1DArrayInto2DArray.java) |
| 2319 | Check if Matrix Is X-Matrix | [LC2319](leetcode/matrix/LC2319_CheckIfMatrixIsXMatrix.java) |
| 2643 | Row With Maximum Ones | [LC2643](leetcode/matrix/LC2643_RowWithMaximumOnes.java) |

---

## GeeksforGeeks

### Strings

| Problem | File |
|---|---|
| Check if a string has more vowels or consonants (Yes / No / Same) | [CheckConsonantsAndVowelsGFG.java](geeksforgeeks/strings/CheckConsonantsAndVowelsGFG.java) |

---

## College Coursework · DSA in C

> **Not part of the main Java track.** This is my university DSA coursework, written in C. Kept here because a concept learnt is a concept learnt, whatever the language.

| File | Topic |
|---|---|
| [Stack_Array.c](college-dsa-in-c/Stack_Array.c) | Stack using an array: push, pop, peek, size, display (overflow/underflow checks) |
| [Stack_LinkedList.c](college-dsa-in-c/Stack_LinkedList.c) | Stack using a linked list: push, pop, peek, display with `malloc`/`free` |
| [Queue_Array.c](college-dsa-in-c/Queue_Array.c) | Linear queue using an array: enqueue, dequeue, peek, display with front/rear |
| [Queue_LinkedList.c](college-dsa-in-c/Queue_LinkedList.c) | Queue using a linked list: enqueue, dequeue, peek, display with front/rear pointers |

---

## Roadmap

- [x] Java basics
- [x] Arrays, prefix sum, Kadane's algorithm, two pointers, sliding window (fixed + variable size)
- [x] Basic sorting and binary search
- [x] 2D arrays
- [ ] Strings (in depth)
- [ ] TUF foundation plan (10 days, 7–16 Dec 2026): Java basics ✅ · Patterns ✅ · Basic arrays ✅ · Time complexity ✅ (Collections pending) · Basic hashing 🟡 · rest pending
- [ ] Recursion & backtracking
- [x] OOP basics: classes, constructors, inheritance, polymorphism, abstraction, encapsulation (TUF reset)
- [ ] Linked lists, stacks, queues (stack & queue done in C for college — Java pending)
- [ ] Trees and graphs

## How to run a file

```bash
java 02-arrays/PrefixSum.java
```

Java 11+ can run a single `.java` file directly without `javac`.

For the C files:

```bash
gcc college-dsa-in-c/Stack_Array.c -o stack && ./stack
```

---

**Author:** Anirudh Kakarla

_Last updated: 19 Dec 2026_
