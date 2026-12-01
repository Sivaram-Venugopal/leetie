// ──────────────────────────────────────────────────
// Problem  : 28. Find the Index of the First Occurrence in a String
// Difficulty: Easy
// Tags     : Two Pointers, String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm
// Link     : https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
// Runtime  : 1 ms (beats 58%)
// Memory   : 42940000 (beats 25%)
// Language : java
// Copyright: (c) 2026 Sivaram-Venugopal. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int strStr(String haystack, String needle) {
        int index = 0;
        for(int i=0;i<=haystack.length()- needle.length();i++){
            String sub = haystack.substring(i,i+needle.length());
            if(sub.equals(needle)){
                return i;
            }
        }
        return -1;
    }
}