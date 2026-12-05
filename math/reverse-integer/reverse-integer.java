// Reverse Integer (Math, Easy)
// https://firecode.io/problems/java/reverse-integer?ref=gh

public class Solution {
  public int reverse(int input) {
    int reversed = 0, n = input;
    while (n > 0) {
      int unitsDigit = n % 10;
      reversed = (reversed * 10) + unitsDigit;
      n = n / 10;
    }
    return reversed;
  }
}
