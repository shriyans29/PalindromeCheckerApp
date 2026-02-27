//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class UseCase10PalindromeCheckerApp {

            public static void main(String[] args) {

                // Input string with spaces and mixed case
                String input = "Never Odd Or Even";

                // Normalize the string:
                // 1. Convert to lowercase
                // 2. Remove all spaces using regex
                String normalized = input.toLowerCase().replaceAll("\\s+", "");

                // Palindrome check using two-pointer approach
                int start = 0;
                int end = normalized.length() - 1;

                boolean isPalindrome = true;

                while (start < end) {
                    if (normalized.charAt(start) != normalized.charAt(end)) {
                        isPalindrome = false;
                        break;
                    }
                    start++;
                    end--;
                }

                // Print result
                if (isPalindrome) {
                    System.out.println("\"" + input + "\" is a Palindrome");
                } else {
                    System.out.println("\"" + input + "\" is NOT a Palindrome");
                }
            }
        }
    }
}