package utilities.string.domain;

public class UserNameExtractor {

   public static String extractUsername(String email) {
       String trimmed = email.trim();
       String normalizedEmail = trimmed.toLowerCase();
       int comercialAt = normalizedEmail.indexOf("@");
       if (comercialAt > 0) {
           return normalizedEmail.substring(0, comercialAt);
       }
       else {
           String textError = "INVALID";
           return textError;
       }
   }
}
