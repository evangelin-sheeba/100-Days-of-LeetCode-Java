# Day 1 – Two Sum

**LeetCode Problem:** #1

**Topic:** Arrays and HashMap

**Language:** Java

**Difficulty:** Easy

## Problem
Find two numbers in an array whose sum
equals the given target and return their indices.

## Approach 1: Brute Force
- Used nested loops.
- Checked every possible pair.
- Returned indices when the sum matched.

Time Complexity: O(n²)
Space Complexity: O(1)

## Approach 2: HashMap
- Used HashMap to store numbers and indices.
- Calculated the complement.
- Checked whether the complement existed.
- Returned the two indices when found.

Time Complexity: O(n) average
Space Complexity: O(n)

## What I Learned
- Array traversal
- Nested loops
- HashMap
- Key-value pairs
- Complement technique
- Time and space complexity
