public class ReverseString {

    // b) Method that takes a String and returns its reverse
    public static String reverseString(String input) {

        StringBuilder reversed = new StringBuilder();

        // Loop from last character to first
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        return reversed.toString();
    }

    public static void main(String[] args) {

        String original = "Hello World";

        String reversed = reverseString(original);

        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);
    }
}