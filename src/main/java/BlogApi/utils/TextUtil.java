package BlogApi.utils;

public class TextUtil {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean isNotEmpty(String text) {
        return !isEmpty(text);
    }

    public static String cleanText(String text) {
        if (isEmpty(text)) {
            return "";
        }

        return text.trim().replaceAll("\\s+", " ");
    }

    public static String capitalize(String text) {
        if (isEmpty(text)) {
            return "";
        }

        text = cleanText(text);

        return text.substring(0, 1).toUpperCase()
                + text.substring(1);
    }

    public static boolean containsText(String text, String search) {
        if (isEmpty(text) || isEmpty(search)) {
            return false;
        }

        return text.toLowerCase().contains(search.toLowerCase());
    }
}