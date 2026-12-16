# Day 2 – Palindrome Number

**LeetCode Problem:** #9

**Topic:** Mathematics

**Language:** Java

**Difficulty:** Easy

## Problem
Given an integer x, determine whether it reads the same forward and backward.

## Approach: Reverse Half of the Number

- Checked whether the number is negative.
- Extracted the last digit using `% 10`.
- Built the reversed half of the number.
- Removed the last digit using `/ 10`.
- Compared both halves.

## Important Concepts Learned
- Modulo operator (%)
- Integer division (/)
- While loop
- Number reversal
- Odd and even digit handling

## Complexity Analysis
- Time Complexity: O(log n)
- Space Complexity: O(1)

## Learning Outcome
Learned how to check a palindrome number without converting it into a String.
