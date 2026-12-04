// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh
// Solved 2026-12-04

public class Solution {
  public boolean isPalindrome(String str) {
    if (str.length() < 2) return true;
    int len = str.length();
    for (int i = 0; i < len / 2; i++) {
      char l = Character.toLowerCase(str.charAt(i));
      char r = Character.toLowerCase(str.charAt(len - 1 - i));
      if (l != r) return false;
    }
    return true;
  }
}
