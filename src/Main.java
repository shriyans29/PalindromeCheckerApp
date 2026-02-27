//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class UseCase4PalindromeCheckerApp {

            public static void main(String[] args) {

                // String to be checked
                String word = "radar";

                // Convert string to character array
                char[] characters = word.toCharArray();

                // Two-pointer approach
                int start = 0;
                int end = characters.length - 1;

                boolean isPalindrome = true;

                while (start < end) {
                    if (characters[start] != characters[end]) {
                        isPalindrome = false;
                        break;
                    }
                    start++;
                    end--;
                }

                // Display result
                if (isPalindrome) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }
        }
    }
}