# Reverse Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a signed 32-bit integer `x`, return `x`* with its digits reversed*. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-231, 231 - 1]`, then return `0`.

**Assume the environment does not allow you to store 64-bit integers (signed or unsigned).**

 

Original
Java
**Example 1:**

```
Input: x = 123
Output: 321

```

**Example 2:**

```
Input: x = -123
Output: -321

```

**Example 3:**

```
Input: x = 120
Output: 21

```

 

**Constraints:**

- -231 <= x <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 42.1 MB (beats 47.04%)  
**Submitted:** 2026-12-13T03:27:45.918Z  

```java
class Solution {
    public int reverse(int x) {
        int num = Math.abs(x);
        int r = 0 , ans = 0;
        if(x<=Integer.MAX_VALUE&&x>=Integer.MIN_VALUE){
            while(num!=0){
            r = num%10;
            num/=10;
        if(ans>Integer.MAX_VALUE/10||ans<Integer.MIN_VALUE/10)
        return 0;
            ans = ans*10 + r;
        }
            if(x<0)
        return ans*-1;
        else
        return ans;
        }
        return 0;
       
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-integer/)