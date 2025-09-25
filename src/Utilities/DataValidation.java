package Utilities;

/**
 * @author Swordlake
 */
public final class DataValidation {

    // ------------------------------------------------------------------------
    public static boolean checkNumberInMinMax(int number, int min, int max) {
        boolean result = true;
        if (number < min || number > max) {
            result = false;
        }
        return result;
    }

    // ------------------------------------------------------------------------
    public static boolean checkStringEmpty(String value) {
        boolean result = true;
        if (value.isEmpty()) {
            result = false;
        }
        return result;
    }

    // ------------------------------------------------------------------------
    public static boolean checkStringLengthInRange(String value, int min, int max) {
        boolean result = true;
        int length;
        if (checkStringEmpty(value)) {
            result = false;
        } else {
            length = value.length();
            if (length < min || length > max) {
                result = false;
            }
        }
        return result;
    }

    // ------------------------------------------------------------------------
    public static boolean checkStringWithFormat(String value, String pattern) {
        boolean result = false;
        if (value.matches(pattern)) {
            result = true;
        }
        return result;
    }

    // More methods here...
     public static boolean isValidDate(String date) throws Exception {
     try{
     if (!checkStringWithFormat(date, "\\d{2}/\\d{2}/\\d{4}")) return false;
     int day = Integer.parseInt(date.substring(0, 2));
     if (day < 1 || day > 31) return false;
     int month = Integer.parseInt(date.substring(3, 5));
     if (month < 1 || month  > 12) return false;
     int year = Integer.parseInt(date.substring(6));
     if ((year%4 == 0 && year % 100 != 0) || year %400 == 0){
         if (month == 2 && day >29) return false;
         if (!(month == 1 || month == 3 || month == 5|| month == 7|| month == 8|| month == 10|| month == 12 )){
           if (day > 30) return false;
         }
     }else{
          if (month == 2 && day >28) return false;
         if (!(month == 1 || month == 3 || month == 5|| month == 7|| month == 8|| month == 10|| month == 12 )){
           if (day > 30) return false;
     }
    
 }
    // More methods here...
 return true;
 }catch (Exception e) {
         System.out.println("Day Month Year must digit!");
         return false;
 }
 }
}

