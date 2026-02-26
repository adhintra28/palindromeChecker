public class UseCase4 {
    public static void main(String[] args) {

        // Original string
        String word = "radar";

        // Convert String to character array
        char[] characters = word.toCharArray();

        // Two-pointer variables
        int start = 0;
        int end = characters.length - 1;

        // Flag to check palindrome
        boolean isPalindrome = true;

        // Two-pointer comparison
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
            System.out.println("The string \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + word + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}
