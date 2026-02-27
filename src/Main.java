//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

// Strategy Interface
        interface PalindromeStrategy {
            boolean checkPalindrome(String input);
        }

// Concrete Strategy 1: Stack-based
        class StackPalindromeStrategy implements PalindromeStrategy {

            @Override
            public boolean checkPalindrome(String input) {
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
        }

// Concrete Strategy 2: Deque-based
        class DequePalindromeStrategy implements PalindromeStrategy {

            @Override
            public boolean checkPalindrome(String input) {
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
        }

// Context class
        class PalindromeContext {

            private PalindromeStrategy strategy;

            // Inject strategy at runtime
            public PalindromeContext(PalindromeStrategy strategy) {
                this.strategy = strategy;
            }

            public boolean execute(String input) {
                return strategy.checkPalindrome(input);
            }
        }

// Application class
        public class UseCase12PalindromeCheckerApp {

            public static void main(String[] args) {

                String word = "level";

                // Choose strategy dynamically
                PalindromeStrategy strategy = new DequePalindromeStrategy();
                // PalindromeStrategy strategy = new StackPalindromeStrategy();

                PalindromeContext context = new PalindromeContext(strategy);

                boolean result = context.execute(word);

                if (result) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }
        }
    }
}