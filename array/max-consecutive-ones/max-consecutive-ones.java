// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    if (nums.length == 0) return 0;
    int ret = 0, cur = 0;
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] == 1) {
        cur++;
      } else cur = 0;
      if (cur > ret) ret = cur;
    }
    return ret;
  }
}
