// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    Set<Character> set = new HashSet<>();
    for (char c: str.toCharArray()) {
      if (set.contains(c)) return false;
      set.add(c);
    }
    return true;
  }
}
