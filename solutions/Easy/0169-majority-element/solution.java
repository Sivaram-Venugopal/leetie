// ──────────────────────────────────────────────────
// Problem  : 169. Majority Element
// Difficulty: Easy
// Tags     : Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
// Link     : https://leetcode.com/problems/majority-element/
// Runtime  : 26 ms (beats 5%)
// Memory   : 56836000 (beats 73%)
// Language : java
// Copyright: (c) 2026 Sivaram-Venugopal. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int count =0, res = 0;
        for(int num: nums){
            map.put(num, map.getOrDefault(num,0)+1);
            if(map.get(num) > count){
                res = num;
                count  = map.get(num);
            }
        }
        return res;
    }
}