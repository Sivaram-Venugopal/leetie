// ──────────────────────────────────────────────────
// Problem  : 125. Valid Palindrome
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/valid-palindrome/
// Runtime  : 3 ms (beats 94%)
// Memory   : 43672000 (beats 81%)
// Language : java
// Copyright: (c) 2026 Sivaram-Venugopal. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPalindrome(String s) {
       int left  = 0;
       int right = s.length() - 1;
       while(left < right){
       if(!Character.isLetterOrDigit(s.charAt(left))){
        left++;
        continue;
       }if(!Character.isLetterOrDigit(s.charAt(right))){
        right--;
        continue;
       }if(Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))){
        return false;

       }
       left++;
       right--;
       }
       return true;
    }
}