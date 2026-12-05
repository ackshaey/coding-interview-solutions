// First Unique Character in a String (String, Easy)
// https://firecode.io/problems/java/first-unique-character-in-a-string?ref=gh

import java.util.LinkedHashMap;
import java.util.Map;

public class Solution {
  public char firstUniqueChar(String str) {
    Map<Character, Integer> map = new HashMap<>();
    char[] charArr = str.toCharArray();
    for (char c: charArr) {
      map.putIfAbsent(c, 0);
      map.put(c, map.get(c)+1);
    }
    for (char c: charArr) {
      if (map.get(c) == 1) return c;
    }
    return '_';
  }
}
