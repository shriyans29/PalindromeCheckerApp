//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

        public class UseCase13PalindromeCheckerApp {

            public static void main(String[] args) {

                String input = "neveroddoreven"; // already normalized for fair comparison

                // Stack-based approach
                long startTime = System.nanoTime();
                boolean stackResult = stackPalindrome(input);
                long endTime = System.nanoTime();
                long stackTime = endTime - startTime;

                // Deque-based approach
                startTime = System.nanoTime();
                boolean dequeResult = dequePalindrome(input);
                endTime = System.nanoTime();
                long dequeTime = endTime - startTime;

                // Recursive approach
                startTime = System.nanoTime();
                boolean recursiveResult = recursivePalindrome(input, 0, input.length() - 1);
                endTime = System.nanoTime();
                long recursiveTime = endTime - startTime;

                // Display results
                System.out.println("Palindrome Performance Comparison");
                System.out.println("--------------------------------");
                System.out.println("Input String       : " + input);
                System.out.println("Stack Result       : " + stackResult + " | Time: " + stackTime + " ns");
                System.out.println("Deque Result       : " + dequeResult + " | Time: " + dequeTime + " ns");
                System.out.println("Recursive Result   : " + recursiveResult + " | Time: " + recursiveTime + " ns");
            }

            // Stack-based palindrome check
            private static boolean stackPalindrome(String input) {
                Stack<Character> stack = new Stack<>();

                for (char ch : input.toCharArray()) {
                    stack.push(ch);
                }

                for (int i = 0; i < input.length(); i++) {
                    if (input.charAt(i) != stack.pop()) {
                        return false;
                    }
                }
                return true;
            }

            // Deque-based palindrome check
            private static boolean dequePalindrome(String input) {
                Deque<Character> deque = new ArrayDeque<>();

                for (char ch : input.toCharArray()) {
                    deque.addLast(ch);
                }

                while (deque.size() > 1) {
                    if (deque.removeFirst() != deque.removeLast()) {
                        return false;
                    }
                }
                return true;
            }

            // Recursive palindrome check
            private static boolean recursivePalindrome(String input, int start, int end) {
                if (start >= end) {
                    return true;
                }
                if (input.charAt(start) != input.charAt(end)) {
                    return false;
                }
                return recursivePalindrome(input, start + 1, end - 1);
            }
        }
    }
}