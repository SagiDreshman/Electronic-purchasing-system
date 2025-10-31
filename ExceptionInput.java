package NaamaDrory_TomerFridler;

public class ExceptionInput {

    public static boolean checkIsString(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        if (!str.matches(".*[a-zA-Z].*")) {
            return false;
        }
        if (str.matches(".*[^a-zA-Z0-9].*")) {
            return false;
        }
        return true;
    }


    public static boolean checkIsDouble(String numStr) {
        try {
            Double.parseDouble(numStr);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
