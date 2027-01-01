# Java DSA Practice

I use this repository to prepare for software engineering interviews. Most solutions are in Java, with occasional C++ submissions.

## Why I keep this repository

When I revisit a problem, I want to remember what made an approach work. For example, both *Two Sum* and *Two Sum II* ask for a pair of numbers. The sorted input in the second problem makes it possible to move two pointers toward each other.

## Tech Stack

- **Primary language** — Java
- **Platform** — LeetCode
- **Progress tracking** — GitHub Actions

## Repository Structure

Each problem has its own folder at the repository root. For example, [0001-two-sum](./0001-two-sum/) contains the [problem statement](./0001-two-sum/README.md) and my [Java solution](./0001-two-sum/solution.java).

<!-- solved-topics:start -->
## Topics Covered

[Array](#array) · [Backtracking](#backtracking) · [Binary Lifting](#binary-lifting) · [Binary Search](#binary-search) · [Binary Search Tree](#binary-search-tree) · [Binary Tree](#binary-tree) · [Bit Manipulation](#bit-manipulation) · [Bracket Sequences](#bracket-sequences) · [Breadth-First Search](#breadth-first-search) · [Brute-Force Search](#brute-force-search) · [Bucket Sort](#bucket-sort) · [Combinatorics](#combinatorics) · [Complete Knapsack](#complete-knapsack) · [Counting](#counting) · [Data Stream](#data-stream) · [Depth-First Search](#depth-first-search) · [Design](#design) · [Directed Acyclic Graph](#directed-acyclic-graph) · [Divide and Conquer](#divide-and-conquer) · [DP on Trees](#dp-on-trees) · [Dynamic Programming](#dynamic-programming) · [Enumeration](#enumeration) · [Floyd's Cycle Finding Algorithm](#floyds-cycle-finding-algorithm) · [Game Theory](#game-theory) · [Graph](#graph) · [Greedy](#greedy) · [Hash Function](#hash-function) · [Hash Table](#hash-table) · [Heap (Priority Queue)](#heap-priority-queue) · [Interactive](#interactive) · [Knapsack Problem](#knapsack-problem) · [Linked List](#linked-list) · [Longest Common Subsequence](#longest-common-subsequence) · [Longest Increasing Subsequence](#longest-increasing-subsequence) · [Lowest Common Ancestor](#lowest-common-ancestor) · [Manacher](#manacher) · [Math](#math) · [Matrix](#matrix) · [Memoization](#memoization) · [Merge Sort](#merge-sort) · [Minimax](#minimax) · [Number Theory](#number-theory) · [Prefix Sum](#prefix-sum) · [Quickselect](#quickselect) · [Quicksort](#quicksort) · [Recursion](#recursion) · [Simulation](#simulation) · [Sliding Window](#sliding-window) · [Sorting](#sorting) · [Stack](#stack) · [String](#string) · [String Matching](#string-matching) · [Topological Sort](#topological-sort) · [Tournament Sort](#tournament-sort) · [Tree](#tree) · [Trie](#trie) · [Two Pointers](#two-pointers) · [Union-Find](#union-find) · [Zero-Sum Game](#zero-sum-game)

## Featured Problem Patterns

| Pattern | Example problems |
| --- | --- |
| Hashing | [Two Sum](./0001-two-sum/), [Group Anagrams](./0049-group-anagrams/) |
| Two Pointers | [Container With Most Water](./0011-container-with-most-water/), [Valid Palindrome](./0125-valid-palindrome/), [3Sum](./0015-3sum/) |
| Sliding Window | [Longest Substring Without Repeating Characters](./0003-longest-substring-without-repeating-characters/), [Minimum Window Substring](./0076-minimum-window-substring/) |
| Binary Search | [Search in Rotated Sorted Array](./0033-search-in-rotated-sorted-array/), [Find Minimum in Rotated Sorted Array](./0153-find-minimum-in-rotated-sorted-array/) |
| Linked Lists | [Reverse Linked List](./0206-reverse-linked-list/), [Reorder List](./0143-reorder-list/) |
| Tree Traversal | [Binary Tree Level Order Traversal](./0102-binary-tree-level-order-traversal/), [Maximum Depth of Binary Tree](./0104-maximum-depth-of-binary-tree/) |
| Backtracking | [Combination Sum](./0039-combination-sum/), [Word Search](./0079-word-search/) |
| Graphs | [Number of Islands](./0200-number-of-islands/), [Course Schedule](./0207-course-schedule/) |
| Dynamic Programming | [House Robber](./0198-house-robber/), [Coin Change](./0322-coin-change/), [Longest Common Subsequence](./1250-longest-common-subsequence/) |

## How I Revise

1. Read the constraints and work through a small example.
2. Solve it again before opening my previous submission.
3. Compare time and space complexity, then test edge cases.

## LeetCode Progress

| Metric | Count |
| --- | ---: |
| [LeetCode profile · nxndinisah](https://leetcode.com/u/nxndinisah/) | 93 |
| **Unique problems in this repository** | **93** |
| Topics | 59 |
| Easy | 33 |
| Medium | 52 |
| Hard | 8 |

Each problem counts once in the total and can appear under several topics. Topic tags describe the problem and may include approaches I did not use.

# LeetCode Topics

## Array

| Problem Name | Difficulty |
| --- | --- |
| [0001-two-sum](./0001-two-sum/) | Easy |
| [0011-container-with-most-water](./0011-container-with-most-water/) | Medium |
| [0015-3sum](./0015-3sum/) | Medium |
| [0033-search-in-rotated-sorted-array](./0033-search-in-rotated-sorted-array/) | Medium |
| [0039-combination-sum](./0039-combination-sum/) | Medium |
| [0048-rotate-image](./0048-rotate-image/) | Medium |
| [0049-group-anagrams](./0049-group-anagrams/) | Medium |
| [0053-maximum-subarray](./0053-maximum-subarray/) | Medium |
| [0054-spiral-matrix](./0054-spiral-matrix/) | Medium |
| [0055-jump-game](./0055-jump-game/) | Medium |
| [0056-merge-intervals](./0056-merge-intervals/) | Medium |
| [0057-insert-interval](./0057-insert-interval/) | Medium |
| [0073-set-matrix-zeroes](./0073-set-matrix-zeroes/) | Medium |
| [0079-word-search](./0079-word-search/) | Medium |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](./0105-construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium |
| [0121-best-time-to-buy-and-sell-stock](./0121-best-time-to-buy-and-sell-stock/) | Easy |
| [0128-longest-consecutive-sequence](./0128-longest-consecutive-sequence/) | Medium |
| [0139-word-break](./0139-word-break/) | Medium |
| [0152-maximum-product-subarray](./0152-maximum-product-subarray/) | Medium |
| [0153-find-minimum-in-rotated-sorted-array](./0153-find-minimum-in-rotated-sorted-array/) | Medium |
| [0167-two-sum-ii---input-array-is-sorted](./0167-two-sum-ii---input-array-is-sorted/) | Medium |
| [0198-house-robber](./0198-house-robber/) | Medium |
| [0200-number-of-islands](./0200-number-of-islands/) | Medium |
| [0212-word-search-ii](./0212-word-search-ii/) | Hard |
| [0213-house-robber-ii](./0213-house-robber-ii/) | Medium |
| [0217-contains-duplicate](./0217-contains-duplicate/) | Easy |
| [0238-product-of-array-except-self](./0238-product-of-array-except-self/) | Medium |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0300-longest-increasing-subsequence](./0300-longest-increasing-subsequence/) | Medium |
| [0322-coin-change](./0322-coin-change/) | Medium |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |
| [0417-pacific-atlantic-water-flow](./0417-pacific-atlantic-water-flow/) | Medium |
| [0435-non-overlapping-intervals](./0435-non-overlapping-intervals/) | Medium |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |
| [1833-find-the-highest-altitude](./1833-find-the-highest-altitude/) | Easy |
| [2053-kth-distinct-string-in-an-array](./2053-kth-distinct-string-in-an-array/) | Easy |
| [2324-find-triangular-sum-of-an-array](./2324-find-triangular-sum-of-an-array/) | Medium |
| [3799-unique-3-digit-even-numbers](./3799-unique-3-digit-even-numbers/) | Easy |
| [3842-toggle-light-bulbs](./3842-toggle-light-bulbs/) | Easy |
| [4080-smallest-missing-multiple-of-k](./4080-smallest-missing-multiple-of-k/) | Easy |
| [4107-find-missing-elements](./4107-find-missing-elements/) | Easy |

## Backtracking

| Problem Name | Difficulty |
| --- | --- |
| [0039-combination-sum](./0039-combination-sum/) | Medium |
| [0079-word-search](./0079-word-search/) | Medium |
| [0212-word-search-ii](./0212-word-search-ii/) | Hard |
| [3635-smallest-divisible-digit-product-ii](./3635-smallest-divisible-digit-product-ii/) | Hard |

## Binary Lifting

| Problem Name | Difficulty |
| --- | --- |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |

## Binary Search

| Problem Name | Difficulty |
| --- | --- |
| [0033-search-in-rotated-sorted-array](./0033-search-in-rotated-sorted-array/) | Medium |
| [0153-find-minimum-in-rotated-sorted-array](./0153-find-minimum-in-rotated-sorted-array/) | Medium |
| [0167-two-sum-ii---input-array-is-sorted](./0167-two-sum-ii---input-array-is-sorted/) | Medium |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0278-first-bad-version](./0278-first-bad-version/) | Easy |
| [0300-longest-increasing-subsequence](./0300-longest-increasing-subsequence/) | Medium |

## Binary Search Tree

| Problem Name | Difficulty |
| --- | --- |
| [0098-validate-binary-search-tree](./0098-validate-binary-search-tree/) | Medium |
| [0230-kth-smallest-element-in-a-bst](./0230-kth-smallest-element-in-a-bst/) | Medium |

## Binary Tree

| Problem Name | Difficulty |
| --- | --- |
| [0098-validate-binary-search-tree](./0098-validate-binary-search-tree/) | Medium |
| [0100-same-tree](./0100-same-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](./0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](./0104-maximum-depth-of-binary-tree/) | Easy |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](./0105-construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium |
| [0124-binary-tree-maximum-path-sum](./0124-binary-tree-maximum-path-sum/) | Hard |
| [0226-invert-binary-tree](./0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](./0230-kth-smallest-element-in-a-bst/) | Medium |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |
| [0572-subtree-of-another-tree](./0572-subtree-of-another-tree/) | Easy |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |

## Bit Manipulation

| Problem Name | Difficulty |
| --- | --- |
| [0190-reverse-bits](./0190-reverse-bits/) | Easy |
| [0191-number-of-1-bits](./0191-number-of-1-bits/) | Easy |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0338-counting-bits](./0338-counting-bits/) | Easy |
| [0371-sum-of-two-integers](./0371-sum-of-two-integers/) | Medium |

## Bracket Sequences

| Problem Name | Difficulty |
| --- | --- |
| [0020-valid-parentheses](./0020-valid-parentheses/) | Easy |

## Breadth-First Search

| Problem Name | Difficulty |
| --- | --- |
| [0100-same-tree](./0100-same-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](./0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](./0104-maximum-depth-of-binary-tree/) | Easy |
| [0133-clone-graph](./0133-clone-graph/) | Medium |
| [0200-number-of-islands](./0200-number-of-islands/) | Medium |
| [0207-course-schedule](./0207-course-schedule/) | Medium |
| [0226-invert-binary-tree](./0226-invert-binary-tree/) | Easy |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |
| [0322-coin-change](./0322-coin-change/) | Medium |
| [0417-pacific-atlantic-water-flow](./0417-pacific-atlantic-water-flow/) | Medium |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |
| [3561-remove-methods-from-project](./3561-remove-methods-from-project/) | Medium |

## Brute-Force Search

| Problem Name | Difficulty |
| --- | --- |
| [0139-word-break](./0139-word-break/) | Medium |

## Bucket Sort

| Problem Name | Difficulty |
| --- | --- |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |

## Combinatorics

| Problem Name | Difficulty |
| --- | --- |
| [0062-unique-paths](./0062-unique-paths/) | Medium |
| [2324-find-triangular-sum-of-an-array](./2324-find-triangular-sum-of-an-array/) | Medium |

## Complete Knapsack

| Problem Name | Difficulty |
| --- | --- |
| [0322-coin-change](./0322-coin-change/) | Medium |

## Counting

| Problem Name | Difficulty |
| --- | --- |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |
| [2053-kth-distinct-string-in-an-array](./2053-kth-distinct-string-in-an-array/) | Easy |
| [3276-minimum-number-of-pushes-to-type-word-ii](./3276-minimum-number-of-pushes-to-type-word-ii/) | Medium |

## Data Stream

| Problem Name | Difficulty |
| --- | --- |
| [0295-find-median-from-data-stream](./0295-find-median-from-data-stream/) | Hard |

## Depth-First Search

| Problem Name | Difficulty |
| --- | --- |
| [0079-word-search](./0079-word-search/) | Medium |
| [0098-validate-binary-search-tree](./0098-validate-binary-search-tree/) | Medium |
| [0100-same-tree](./0100-same-tree/) | Easy |
| [0104-maximum-depth-of-binary-tree](./0104-maximum-depth-of-binary-tree/) | Easy |
| [0124-binary-tree-maximum-path-sum](./0124-binary-tree-maximum-path-sum/) | Hard |
| [0133-clone-graph](./0133-clone-graph/) | Medium |
| [0200-number-of-islands](./0200-number-of-islands/) | Medium |
| [0207-course-schedule](./0207-course-schedule/) | Medium |
| [0211-design-add-and-search-words-data-structure](./0211-design-add-and-search-words-data-structure/) | Medium |
| [0226-invert-binary-tree](./0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](./0230-kth-smallest-element-in-a-bst/) | Medium |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |
| [0417-pacific-atlantic-water-flow](./0417-pacific-atlantic-water-flow/) | Medium |
| [0572-subtree-of-another-tree](./0572-subtree-of-another-tree/) | Easy |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |
| [3561-remove-methods-from-project](./3561-remove-methods-from-project/) | Medium |

## Design

| Problem Name | Difficulty |
| --- | --- |
| [0208-implement-trie-prefix-tree](./0208-implement-trie-prefix-tree/) | Medium |
| [0211-design-add-and-search-words-data-structure](./0211-design-add-and-search-words-data-structure/) | Medium |
| [0295-find-median-from-data-stream](./0295-find-median-from-data-stream/) | Hard |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |

## Directed Acyclic Graph

| Problem Name | Difficulty |
| --- | --- |
| [0207-course-schedule](./0207-course-schedule/) | Medium |

## Divide and Conquer

| Problem Name | Difficulty |
| --- | --- |
| [0023-merge-k-sorted-lists](./0023-merge-k-sorted-lists/) | Hard |
| [0053-maximum-subarray](./0053-maximum-subarray/) | Medium |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](./0105-construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium |
| [0190-reverse-bits](./0190-reverse-bits/) | Easy |
| [0191-number-of-1-bits](./0191-number-of-1-bits/) | Easy |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |

## DP on Trees

| Problem Name | Difficulty |
| --- | --- |
| [0124-binary-tree-maximum-path-sum](./0124-binary-tree-maximum-path-sum/) | Hard |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |

## Dynamic Programming

| Problem Name | Difficulty |
| --- | --- |
| [0005-longest-palindromic-substring](./0005-longest-palindromic-substring/) | Medium |
| [0053-maximum-subarray](./0053-maximum-subarray/) | Medium |
| [0055-jump-game](./0055-jump-game/) | Medium |
| [0062-unique-paths](./0062-unique-paths/) | Medium |
| [0070-climbing-stairs](./0070-climbing-stairs/) | Easy |
| [0091-decode-ways](./0091-decode-ways/) | Medium |
| [0121-best-time-to-buy-and-sell-stock](./0121-best-time-to-buy-and-sell-stock/) | Easy |
| [0124-binary-tree-maximum-path-sum](./0124-binary-tree-maximum-path-sum/) | Hard |
| [0139-word-break](./0139-word-break/) | Medium |
| [0152-maximum-product-subarray](./0152-maximum-product-subarray/) | Medium |
| [0198-house-robber](./0198-house-robber/) | Medium |
| [0213-house-robber-ii](./0213-house-robber-ii/) | Medium |
| [0300-longest-increasing-subsequence](./0300-longest-increasing-subsequence/) | Medium |
| [0322-coin-change](./0322-coin-change/) | Medium |
| [0338-counting-bits](./0338-counting-bits/) | Easy |
| [0435-non-overlapping-intervals](./0435-non-overlapping-intervals/) | Medium |
| [0647-palindromic-substrings](./0647-palindromic-substrings/) | Medium |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1013-fibonacci-number](./1013-fibonacci-number/) | Easy |
| [1250-longest-common-subsequence](./1250-longest-common-subsequence/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |

## Enumeration

| Problem Name | Difficulty |
| --- | --- |
| [3626-smallest-divisible-digit-product-i](./3626-smallest-divisible-digit-product-i/) | Easy |
| [3799-unique-3-digit-even-numbers](./3799-unique-3-digit-even-numbers/) | Easy |

## Floyd's Cycle Finding Algorithm

| Problem Name | Difficulty |
| --- | --- |
| [0141-linked-list-cycle](./0141-linked-list-cycle/) | Easy |

## Game Theory

| Problem Name | Difficulty |
| --- | --- |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |

## Graph

| Problem Name | Difficulty |
| --- | --- |
| [0133-clone-graph](./0133-clone-graph/) | Medium |
| [0207-course-schedule](./0207-course-schedule/) | Medium |
| [1791-find-center-of-star-graph](./1791-find-center-of-star-graph/) | Easy |
| [3561-remove-methods-from-project](./3561-remove-methods-from-project/) | Medium |

## Greedy

| Problem Name | Difficulty |
| --- | --- |
| [0011-container-with-most-water](./0011-container-with-most-water/) | Medium |
| [0055-jump-game](./0055-jump-game/) | Medium |
| [0435-non-overlapping-intervals](./0435-non-overlapping-intervals/) | Medium |
| [3276-minimum-number-of-pushes-to-type-word-ii](./3276-minimum-number-of-pushes-to-type-word-ii/) | Medium |
| [3635-smallest-divisible-digit-product-ii](./3635-smallest-divisible-digit-product-ii/) | Hard |

## Hash Function

| Problem Name | Difficulty |
| --- | --- |
| [0572-subtree-of-another-tree](./0572-subtree-of-another-tree/) | Easy |

## Hash Table

| Problem Name | Difficulty |
| --- | --- |
| [0001-two-sum](./0001-two-sum/) | Easy |
| [0003-longest-substring-without-repeating-characters](./0003-longest-substring-without-repeating-characters/) | Medium |
| [0049-group-anagrams](./0049-group-anagrams/) | Medium |
| [0073-set-matrix-zeroes](./0073-set-matrix-zeroes/) | Medium |
| [0076-minimum-window-substring](./0076-minimum-window-substring/) | Hard |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](./0105-construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium |
| [0128-longest-consecutive-sequence](./0128-longest-consecutive-sequence/) | Medium |
| [0133-clone-graph](./0133-clone-graph/) | Medium |
| [0139-word-break](./0139-word-break/) | Medium |
| [0141-linked-list-cycle](./0141-linked-list-cycle/) | Easy |
| [0208-implement-trie-prefix-tree](./0208-implement-trie-prefix-tree/) | Medium |
| [0217-contains-duplicate](./0217-contains-duplicate/) | Easy |
| [0242-valid-anagram](./0242-valid-anagram/) | Easy |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |
| [0424-longest-repeating-character-replacement](./0424-longest-repeating-character-replacement/) | Medium |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |
| [2053-kth-distinct-string-in-an-array](./2053-kth-distinct-string-in-an-array/) | Easy |
| [3276-minimum-number-of-pushes-to-type-word-ii](./3276-minimum-number-of-pushes-to-type-word-ii/) | Medium |
| [3799-unique-3-digit-even-numbers](./3799-unique-3-digit-even-numbers/) | Easy |
| [3842-toggle-light-bulbs](./3842-toggle-light-bulbs/) | Easy |
| [4080-smallest-missing-multiple-of-k](./4080-smallest-missing-multiple-of-k/) | Easy |
| [4107-find-missing-elements](./4107-find-missing-elements/) | Easy |

## Heap (Priority Queue)

| Problem Name | Difficulty |
| --- | --- |
| [0023-merge-k-sorted-lists](./0023-merge-k-sorted-lists/) | Hard |
| [0295-find-median-from-data-stream](./0295-find-median-from-data-stream/) | Hard |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |

## Interactive

| Problem Name | Difficulty |
| --- | --- |
| [0278-first-bad-version](./0278-first-bad-version/) | Easy |

## Knapsack Problem

| Problem Name | Difficulty |
| --- | --- |
| [0322-coin-change](./0322-coin-change/) | Medium |

## Linked List

| Problem Name | Difficulty |
| --- | --- |
| [0019-remove-nth-node-from-end-of-list](./0019-remove-nth-node-from-end-of-list/) | Medium |
| [0021-merge-two-sorted-lists](./0021-merge-two-sorted-lists/) | Easy |
| [0023-merge-k-sorted-lists](./0023-merge-k-sorted-lists/) | Hard |
| [0141-linked-list-cycle](./0141-linked-list-cycle/) | Easy |
| [0143-reorder-list](./0143-reorder-list/) | Medium |
| [0206-reverse-linked-list](./0206-reverse-linked-list/) | Easy |

## Longest Common Subsequence

| Problem Name | Difficulty |
| --- | --- |
| [1250-longest-common-subsequence](./1250-longest-common-subsequence/) | Medium |

## Longest Increasing Subsequence

| Problem Name | Difficulty |
| --- | --- |
| [0300-longest-increasing-subsequence](./0300-longest-increasing-subsequence/) | Medium |

## Lowest Common Ancestor

| Problem Name | Difficulty |
| --- | --- |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |

## Manacher

| Problem Name | Difficulty |
| --- | --- |
| [0005-longest-palindromic-substring](./0005-longest-palindromic-substring/) | Medium |

## Math

| Problem Name | Difficulty |
| --- | --- |
| [0048-rotate-image](./0048-rotate-image/) | Medium |
| [0062-unique-paths](./0062-unique-paths/) | Medium |
| [0070-climbing-stairs](./0070-climbing-stairs/) | Easy |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0371-sum-of-two-integers](./0371-sum-of-two-integers/) | Medium |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1013-fibonacci-number](./1013-fibonacci-number/) | Easy |
| [1446-angle-between-hands-of-a-clock](./1446-angle-between-hands-of-a-clock/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |
| [2324-find-triangular-sum-of-an-array](./2324-find-triangular-sum-of-an-array/) | Medium |
| [2608-count-the-digits-that-divide-a-number](./2608-count-the-digits-that-divide-a-number/) | Easy |
| [3626-smallest-divisible-digit-product-i](./3626-smallest-divisible-digit-product-i/) | Easy |
| [3635-smallest-divisible-digit-product-ii](./3635-smallest-divisible-digit-product-ii/) | Hard |
| [3894-traffic-signal-color](./3894-traffic-signal-color/) | Easy |

## Matrix

| Problem Name | Difficulty |
| --- | --- |
| [0048-rotate-image](./0048-rotate-image/) | Medium |
| [0054-spiral-matrix](./0054-spiral-matrix/) | Medium |
| [0073-set-matrix-zeroes](./0073-set-matrix-zeroes/) | Medium |
| [0079-word-search](./0079-word-search/) | Medium |
| [0200-number-of-islands](./0200-number-of-islands/) | Medium |
| [0212-word-search-ii](./0212-word-search-ii/) | Hard |
| [0417-pacific-atlantic-water-flow](./0417-pacific-atlantic-water-flow/) | Medium |

## Memoization

| Problem Name | Difficulty |
| --- | --- |
| [0070-climbing-stairs](./0070-climbing-stairs/) | Easy |
| [0139-word-break](./0139-word-break/) | Medium |
| [1013-fibonacci-number](./1013-fibonacci-number/) | Easy |

## Merge Sort

| Problem Name | Difficulty |
| --- | --- |
| [0023-merge-k-sorted-lists](./0023-merge-k-sorted-lists/) | Hard |

## Minimax

| Problem Name | Difficulty |
| --- | --- |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |

## Number Theory

| Problem Name | Difficulty |
| --- | --- |
| [2324-find-triangular-sum-of-an-array](./2324-find-triangular-sum-of-an-array/) | Medium |
| [3635-smallest-divisible-digit-product-ii](./3635-smallest-divisible-digit-product-ii/) | Hard |

## Prefix Sum

| Problem Name | Difficulty |
| --- | --- |
| [0238-product-of-array-except-self](./0238-product-of-array-except-self/) | Medium |
| [1833-find-the-highest-altitude](./1833-find-the-highest-altitude/) | Easy |

## Quickselect

| Problem Name | Difficulty |
| --- | --- |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |

## Quicksort

| Problem Name | Difficulty |
| --- | --- |
| [0056-merge-intervals](./0056-merge-intervals/) | Medium |

## Recursion

| Problem Name | Difficulty |
| --- | --- |
| [0021-merge-two-sorted-lists](./0021-merge-two-sorted-lists/) | Easy |
| [0143-reorder-list](./0143-reorder-list/) | Medium |
| [0206-reverse-linked-list](./0206-reverse-linked-list/) | Easy |
| [1013-fibonacci-number](./1013-fibonacci-number/) | Easy |
| [3799-unique-3-digit-even-numbers](./3799-unique-3-digit-even-numbers/) | Easy |

## Simulation

| Problem Name | Difficulty |
| --- | --- |
| [0054-spiral-matrix](./0054-spiral-matrix/) | Medium |
| [2324-find-triangular-sum-of-an-array](./2324-find-triangular-sum-of-an-array/) | Medium |
| [3842-toggle-light-bulbs](./3842-toggle-light-bulbs/) | Easy |
| [3894-traffic-signal-color](./3894-traffic-signal-color/) | Easy |
| [3931-process-string-with-special-operations-i](./3931-process-string-with-special-operations-i/) | Medium |

## Sliding Window

| Problem Name | Difficulty |
| --- | --- |
| [0003-longest-substring-without-repeating-characters](./0003-longest-substring-without-repeating-characters/) | Medium |
| [0076-minimum-window-substring](./0076-minimum-window-substring/) | Hard |
| [0424-longest-repeating-character-replacement](./0424-longest-repeating-character-replacement/) | Medium |

## Sorting

| Problem Name | Difficulty |
| --- | --- |
| [0015-3sum](./0015-3sum/) | Medium |
| [0049-group-anagrams](./0049-group-anagrams/) | Medium |
| [0056-merge-intervals](./0056-merge-intervals/) | Medium |
| [0217-contains-duplicate](./0217-contains-duplicate/) | Easy |
| [0242-valid-anagram](./0242-valid-anagram/) | Easy |
| [0268-missing-number](./0268-missing-number/) | Easy |
| [0295-find-median-from-data-stream](./0295-find-median-from-data-stream/) | Hard |
| [0347-top-k-frequent-elements](./0347-top-k-frequent-elements/) | Medium |
| [0435-non-overlapping-intervals](./0435-non-overlapping-intervals/) | Medium |
| [3276-minimum-number-of-pushes-to-type-word-ii](./3276-minimum-number-of-pushes-to-type-word-ii/) | Medium |
| [3842-toggle-light-bulbs](./3842-toggle-light-bulbs/) | Easy |
| [4107-find-missing-elements](./4107-find-missing-elements/) | Easy |

## Stack

| Problem Name | Difficulty |
| --- | --- |
| [0020-valid-parentheses](./0020-valid-parentheses/) | Easy |
| [0143-reorder-list](./0143-reorder-list/) | Medium |

## String

| Problem Name | Difficulty |
| --- | --- |
| [0003-longest-substring-without-repeating-characters](./0003-longest-substring-without-repeating-characters/) | Medium |
| [0005-longest-palindromic-substring](./0005-longest-palindromic-substring/) | Medium |
| [0020-valid-parentheses](./0020-valid-parentheses/) | Easy |
| [0049-group-anagrams](./0049-group-anagrams/) | Medium |
| [0076-minimum-window-substring](./0076-minimum-window-substring/) | Hard |
| [0079-word-search](./0079-word-search/) | Medium |
| [0091-decode-ways](./0091-decode-ways/) | Medium |
| [0125-valid-palindrome](./0125-valid-palindrome/) | Easy |
| [0139-word-break](./0139-word-break/) | Medium |
| [0208-implement-trie-prefix-tree](./0208-implement-trie-prefix-tree/) | Medium |
| [0211-design-add-and-search-words-data-structure](./0211-design-add-and-search-words-data-structure/) | Medium |
| [0212-word-search-ii](./0212-word-search-ii/) | Hard |
| [0242-valid-anagram](./0242-valid-anagram/) | Easy |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |
| [0344-reverse-string](./0344-reverse-string/) | Easy |
| [0424-longest-repeating-character-replacement](./0424-longest-repeating-character-replacement/) | Medium |
| [0647-palindromic-substrings](./0647-palindromic-substrings/) | Medium |
| [0696-count-binary-substrings](./0696-count-binary-substrings/) | Easy |
| [1250-longest-common-subsequence](./1250-longest-common-subsequence/) | Medium |
| [1894-merge-strings-alternately](./1894-merge-strings-alternately/) | Easy |
| [2053-kth-distinct-string-in-an-array](./2053-kth-distinct-string-in-an-array/) | Easy |
| [3276-minimum-number-of-pushes-to-type-word-ii](./3276-minimum-number-of-pushes-to-type-word-ii/) | Medium |
| [3635-smallest-divisible-digit-product-ii](./3635-smallest-divisible-digit-product-ii/) | Hard |
| [3894-traffic-signal-color](./3894-traffic-signal-color/) | Easy |
| [3931-process-string-with-special-operations-i](./3931-process-string-with-special-operations-i/) | Medium |

## String Matching

| Problem Name | Difficulty |
| --- | --- |
| [0572-subtree-of-another-tree](./0572-subtree-of-another-tree/) | Easy |

## Topological Sort

| Problem Name | Difficulty |
| --- | --- |
| [0207-course-schedule](./0207-course-schedule/) | Medium |

## Tournament Sort

| Problem Name | Difficulty |
| --- | --- |
| [0023-merge-k-sorted-lists](./0023-merge-k-sorted-lists/) | Hard |

## Tree

| Problem Name | Difficulty |
| --- | --- |
| [0098-validate-binary-search-tree](./0098-validate-binary-search-tree/) | Medium |
| [0100-same-tree](./0100-same-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](./0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](./0104-maximum-depth-of-binary-tree/) | Easy |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](./0105-construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium |
| [0124-binary-tree-maximum-path-sum](./0124-binary-tree-maximum-path-sum/) | Hard |
| [0226-invert-binary-tree](./0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](./0230-kth-smallest-element-in-a-bst/) | Medium |
| [0297-serialize-and-deserialize-binary-tree](./0297-serialize-and-deserialize-binary-tree/) | Hard |
| [0572-subtree-of-another-tree](./0572-subtree-of-another-tree/) | Easy |
| [1218-lowest-common-ancestor-of-deepest-leaves](./1218-lowest-common-ancestor-of-deepest-leaves/) | Medium |

## Trie

| Problem Name | Difficulty |
| --- | --- |
| [0139-word-break](./0139-word-break/) | Medium |
| [0208-implement-trie-prefix-tree](./0208-implement-trie-prefix-tree/) | Medium |
| [0211-design-add-and-search-words-data-structure](./0211-design-add-and-search-words-data-structure/) | Medium |
| [0212-word-search-ii](./0212-word-search-ii/) | Hard |

## Two Pointers

| Problem Name | Difficulty |
| --- | --- |
| [0005-longest-palindromic-substring](./0005-longest-palindromic-substring/) | Medium |
| [0011-container-with-most-water](./0011-container-with-most-water/) | Medium |
| [0015-3sum](./0015-3sum/) | Medium |
| [0019-remove-nth-node-from-end-of-list](./0019-remove-nth-node-from-end-of-list/) | Medium |
| [0125-valid-palindrome](./0125-valid-palindrome/) | Easy |
| [0141-linked-list-cycle](./0141-linked-list-cycle/) | Easy |
| [0143-reorder-list](./0143-reorder-list/) | Medium |
| [0167-two-sum-ii---input-array-is-sorted](./0167-two-sum-ii---input-array-is-sorted/) | Medium |
| [0295-find-median-from-data-stream](./0295-find-median-from-data-stream/) | Hard |
| [0344-reverse-string](./0344-reverse-string/) | Easy |
| [0647-palindromic-substrings](./0647-palindromic-substrings/) | Medium |
| [0696-count-binary-substrings](./0696-count-binary-substrings/) | Easy |
| [1894-merge-strings-alternately](./1894-merge-strings-alternately/) | Easy |

## Union-Find

| Problem Name | Difficulty |
| --- | --- |
| [0128-longest-consecutive-sequence](./0128-longest-consecutive-sequence/) | Medium |
| [0200-number-of-islands](./0200-number-of-islands/) | Medium |

## Zero-Sum Game

| Problem Name | Difficulty |
| --- | --- |
| [0909-stone-game](./0909-stone-game/) | Medium |
| [1522-stone-game-iii](./1522-stone-game-iii/) | Hard |

<!-- solved-topics:end -->

<!---LeetCode Topics Start-->
# LeetCode Topics
## Graph Theory
|  |
| ------- |
| [1791-find-center-of-star-graph](https://github.com/nxndinisxh/Leetcode-Solutions/tree/master/1791-find-center-of-star-graph) |
<!---LeetCode Topics End-->