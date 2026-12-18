package utilities.regex;

public class ContactValidatorTest {

        public static void main(String[] args) {
            ContactValidator validator = new ContactValidator();

            System.out.println("--- E-mail ---");
            System.out.println("Esperado true:  " + validator.isValidEmail("ana@escola.com"));
            System.out.println("Esperado true:  " + validator.isValidEmail("ana@escola.com.br"));
            System.out.println("Esperado false: " + validator.isValidEmail("ana@escola"));
            System.out.println("Esperado false: " + validator.isValidEmail(""));

            System.out.println("--- Celular ---");
            System.out.println("Esperado true:  " + validator.isValidCellPhone("(31) 988887777"));
            System.out.println("Esperado false: " + validator.isValidCellPhone("31 88887777"));
            System.out.println("Esperado false: " + validator.isValidCellPhone("(31) 888887777"));

            System.out.println("--- DDD ---");
            System.out.println("Esperado 31:    " + validator.extractAreaCode("(31) 988887777"));
            System.out.println("Esperado vazio: " + validator.extractAreaCode("988887777"));
        }
    }
