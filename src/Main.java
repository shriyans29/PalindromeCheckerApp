//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.Deque;
import java.util.ArrayDeque;

        public class UseCase7PalindromeCheckerApp {

            public static void main(String[] args) {

                // String to be checked
                String word = "racecar";

                // Create a Deque
                Deque<Character> deque = new ArrayDeque<>();

                // Insert characters into deque
                for (int i = 0; i < word.length(); i++) {
                    deque.addLast(word.charAt(i));
                }

                boolean isPalindrome = true;

                // Compare front and rear characters
                while (deque.size() > 1) {
                    char front = deque.removeFirst();
                    char rear = deque.removeLast();

                    if (front != rear) {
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