// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh
// Solved 2026-12-04

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    Set<Character> set = new HashSet<>();
    char[] arr = str.toCharArray();
    for (int i = 0; i < arr.length; i++) {
      char c = arr[i];
      if (set.contains(c)) return false;
      set.add(c);
    }
    return true;
  }
}
