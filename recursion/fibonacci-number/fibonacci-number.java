// Fibonacci Number (Recursion, Easy)
// https://firecode.io/problems/java/fibonacci-number?ref=gh

public class Solution {
  public int fibonacci(int n) {
    if (n < 2) return n;
    return fibonacci(n - 1) + fibonacci(n - 2);
  }
}
