package util;

public class StringUtil {
    public static boolean isLowerCase(String value) {
        for (char c : value.toCharArray()) {
            // Jika ada karakter huruf besar, langsung kembalikan false
            if (Character.isUpperCase(c))
                return false;
        }

        return true;
    }
}