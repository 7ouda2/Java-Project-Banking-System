package bankingsystem;

public class Validation {
    public static boolean isValidName(String name) {
        return name != null && name.matches("[a-zA-Z ]+");
    }

    public static boolean isValidMobile(String mobile) {
return mobile != null && mobile.matches("01[0125][0-9]{8}");    }

    public static boolean isNumeric(String str) {
        if (str == null) return false;
        try {
            Double.valueOf(str);
            return true;
        } catch(NumberFormatException e) {
            return false;
        }
    }
}
