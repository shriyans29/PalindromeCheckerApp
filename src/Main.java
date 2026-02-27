//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class UseCase3PalindromeCheckerApp {

            public static void main(String[] args) {

                // Original string to check
                String original = "level";

                // Reverse the string using loop and concatenation
                String reversed = "";

                for (int i = original.length() - 1; i >= 0; i--) {
                    reversed = reversed + original.charAt(i);
                }

                // Compare original and reversed strings
                if (original.equals(reversed)) {
                    System.out.println(original + " is a Palindrome");
                } else {
                    System.out.println(original + " is NOT a Palindrome");
                }
            }
        }
    }
}