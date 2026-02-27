//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        import java.util.Stack;

        public class UseCase5PalindromeCheckerApp {

            public static void main(String[] args) {

                // String to be checked
                String word = "madam";

                // Create a stack to store characters
                Stack<Character> stack = new Stack<>();

                // Push characters into the stack
                for (int i = 0; i < word.length(); i++) {
                    stack.push(word.charAt(i));
                }

                // Pop characters from stack and build reversed string
                String reversed = "";

                while (!stack.isEmpty()) {
                    reversed = reversed + stack.pop();
                }

                // Compare original and reversed strings
                if (word.equals(reversed)) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }
        }
    }
}