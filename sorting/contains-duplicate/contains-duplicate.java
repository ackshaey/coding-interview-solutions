// Contains Duplicate (Sorting, Easy)
// https://firecode.io/problems/java/contains-duplicate?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public boolean containsDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int n: nums) {
      if (seen.contains(n)) return true;
      seen.add(n);
    }
    return false;
  }
}
