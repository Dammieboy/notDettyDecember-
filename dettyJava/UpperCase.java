public class UpperCase {

    public static void main(String[] args) {
    
        String message = "The lord is good";
        String result = convertToUpper(message);
        System.out.println("Uppercase: " + result);
    }

    public static String convertToUpper(String text) {
        String result = "";

        for (int letter = 0; letter < text.length(); letter++) {
            char currentChar = text.charAt(letter);
            char upperChar = Character.toUpperCase(currentChar);
            result += upperChar;
        }

        return result;
    }
}














