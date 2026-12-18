package utilities.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContactValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");
    private static final Pattern CELL_PHONE_PATTERN = Pattern.compile("\\(\\d{2}\\) 9\\d{8}");
    private static final Pattern AREA_CODE_PATTERN = Pattern.compile("\\((\\d{2})\\)");
    private static final String NOT_FOUND = "";

    public boolean isValidCellPhone(String cellPhone) {
        Matcher matcher = CELL_PHONE_PATTERN.matcher(cellPhone);
        return matcher.matches();
    }

    public String extractAreaCode(String cellPhone) {
        Matcher matcher = AREA_CODE_PATTERN.matcher(cellPhone);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return NOT_FOUND;
    }

    public boolean isValidEmail(String email) {
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }
}
