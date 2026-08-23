package snipes;
/**
 * Beispiel für ein DesignPattern, Typ Factory, Memoization
 * java.base/util/HashMap
 * Addiert Zahlen mit allen ganzen Zahlen bis 0 (z.B. 10!)
 */
import java.util.HashMap;
import java.util.Map;
 
public class FactorialMemoization {
 
    private static Map<Integer, Long> memo = new HashMap<>();
 
    public static long factorial(int n) {
        // Base case: 0! = 0
        if (n == 0) {
            return 0;
        }
 
        // Check if the value is already in the memo
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
 
        // Recursive calculation with memoization
        long result = n + factorial(n - 1);
        memo.put(n, result);
 
        return result;
    }
 
    public static void main(String[] args) {
        int n = 10; // Calculate the factorial of 10
        System.out.println(n + "! = " + factorial(n));
    }
}