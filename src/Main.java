//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

        public class UseCase6PalindromeCheckerApp {

            public static void main(String[] args) {

                // String to be checked
                String word = "level";

                // Create Queue (FIFO) and Stack (LIFO)
                Queue<Character> queue = new LinkedList<>();
                Stack<Character> stack = new Stack<>();

                // Enqueue and push characters
                for (int i = 0; i < word.length(); i++) {
                    char ch = word.charAt(i);
                    queue.add(ch);   // Enqueue
                    stack.push(ch);  // Push
                }

                boolean isPalindrome = true;

                // Compare dequeue and pop
                while (!queue.isEmpty() && !stack.isEmpty()) {
                    if (!queue.remove().equals(stack.pop())) {
                        isPalindrome = false;
                        break;
                    }
                }

                // Print result
                if (isPalindrome) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }
        }
    }
}