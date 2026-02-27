//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class UseCase9PalindromeCheckerApp {

            public static void main(String[] args) {

                // String to be checked
                String word = "level";

                // Call recursive palindrome check
                boolean isPalindrome = isPalindrome(word, 0, word.length() - 1);

                // Print result
                if (isPalindrome) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }

            // Recursive method to check palindrome
            private static boolean isPalindrome(String word, int start, int end) {

                // Base condition: pointers crossed or met
                if (start >= end) {
                    return true;
                }

                // If characters do not match
                if (word.charAt(start) != word.charAt(end)) {
                    return false;
                }

                // Recursive call with reduced problem
                return isPalindrome(word, start + 1, end - 1);
            }
        }
    }
}