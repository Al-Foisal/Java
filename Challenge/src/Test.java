import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        String word1 = "First";
        String word2 = "Second";
        int numSpaces = 5; // The desired number of spaces

        // Create a format string with the specified number of spaces
        String formatString = "%s%" + numSpaces + "s%s";

        // Apply the format string
        String result = String.format(formatString, word1, "", word2);

        System.out.println(result);

    }
}
