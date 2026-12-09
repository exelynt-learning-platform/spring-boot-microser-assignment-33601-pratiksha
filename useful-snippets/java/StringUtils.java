public class StringUtils {

    // Check whether a string is empty or null
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    // Reverse a string
    public static String reverse(String value) {
        if (value == null) {
            return null;
        }

        return new StringBuilder(value).reverse().toString();
    }

    // Convert a string to uppercase
    public static String toUpperCase(String value) {
        if (value == null) {
            return null;
        }

        return value.toUpperCase();
    }

    public static void main(String[] args) {
        System.out.println("Reverse: " + reverse("Java"));
        System.out.println("Uppercase: " + toUpperCase("hello"));
        System.out.println("Is Empty: " + isEmpty(""));
    }
}