// LeetCode 58 - Length of Last Word
// Difficulty: Easy
// Time: O(n)
// Space: O(n)

class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.split(" ");
        return words[words.length - 1].length();
    }
}