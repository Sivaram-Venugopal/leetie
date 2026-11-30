// ──────────────────────────────────────────────────
// Problem  : 189. Rotate Array
// Difficulty: Medium
// Tags     : Array, Math, Two Pointers
// Link     : https://leetcode.com/problems/rotate-array/
// Runtime  : 5 ms (beats 81%)
// Memory   : 268400000 (beats 56%)
// Language : java
// Copyright: (c) 2026 Sivaram-Venugopal. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public void rotate(int[] nums, int k) {
        k %= nums.length;
        if (k == 0) return;
        int left = 0;
        int right = nums.length - k-1 ;
        int nextLeft = right + 1;
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
                }
        right = nums.length - 1;
        while(nextLeft < right){
            int temp = nums[nextLeft];
            nums[nextLeft] = nums[right];
            nums[right] = temp;
            nextLeft++;
            right--;
        }    
        left = 0;
        right = nums.length-1;
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }  
    }
}