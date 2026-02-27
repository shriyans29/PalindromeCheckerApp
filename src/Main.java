//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        public class UseCase2PalindromeCheckerApp {

            public static void main(String[] args) {

                // Hardcoded string
                String word = "madam";

                // Reverse the string
                String reversed = "";
                for (int i = word.length() - 1; i >= 0; i--) {
                    reversed = reversed + word.charAt(i);
                }

                // Check palindrome
                if (word.equals(reversed)) {
                    System.out.println(word + " is a Palindrome");
                } else {
                    System.out.println(word + " is NOT a Palindrome");
                }
            }
        }
    }
}