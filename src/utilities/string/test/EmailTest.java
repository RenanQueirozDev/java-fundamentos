package utilities.string.test;

import utilities.string.domain.UserNameExtractor;

public class EmailTest {

    public static void main(String[] args) {
        String spacedEmail = "  Renan.Maciel@escola.com ";
        String emailWithoutAt = "renan.escola.com";
        String emailStartingWithAt = "@escola.com";
        String singleLetterEmail = "a@escola.com";

        System.out.println(UserNameExtractor.extractUsername(spacedEmail));
        System.out.println(UserNameExtractor.extractUsername(emailWithoutAt));
        System.out.println(UserNameExtractor.extractUsername(emailStartingWithAt));
        System.out.println(UserNameExtractor.extractUsername(singleLetterEmail));
    }
}