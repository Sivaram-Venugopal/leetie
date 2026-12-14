// ──────────────────────────────────────────────────
// Problem  : 1768. Merge Strings Alternately
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/merge-strings-alternately/
// Runtime  : 1 ms (beats 98%)
// Memory   : 42684000 (beats 44%)
// Language : java
// Copyright: (c) 2026 Sivaram-Venugopal. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int i = 0;
        int j =0;
        while(i < word1.length() && j < word2.length()){
            res.append(word1.charAt(i));
            res.append(word2.charAt(j));
            i++;
            j++;
        }
        while(i < word1.length()){
            res.append(word1.charAt(i));
            i++;
        }
        while(j < word2.length()){
            res.append(word2.charAt(j));
            j++;
        }
        return res.toString();
    }
}