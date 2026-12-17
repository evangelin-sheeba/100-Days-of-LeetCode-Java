# Day 03 – Remove Duplicates from Sorted Array

**Platform:** LeetCode  
**Problem Number:** 26  
**Language:** Java  
**Topic:** Arrays, Two Pointers

### Problem
Remove duplicates from a sorted array in-place and return the number of unique elements.

### Approach
Used the Two Pointers technique:
- `i` tracks the position of the last unique element.
- `j` traverses the array.
- When a new unique element is found, it is placed in the next available position.

### Complexity
- Time Complexity: O(n)
- Space Complexity: O(1)

### Key Learning
Learned how to modify an array in-place using two pointers without creating another array.
