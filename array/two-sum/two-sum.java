// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh
// Solved 2026-12-04

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
      int complement = target - arr[i];
      if (map.containsKey(complement)) {
        return new int[]{map.get(complement), i};
      }
      map.put(arr[i], i);
    }
    return new int[]{};
  }
}
