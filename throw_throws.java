class InvalidAge extends Exception {
    InvalidAge(String message) {
        super(message);
    }
}

class AgeValidator {
    public void validate(int age) throws InvalidAge {
        if (age < 0) {
            throw new InvalidAge("Age should not be negative");
        }
        if (age < 18) {
            throw new InvalidAge("You are not eligible to register");
        }

        System.out.println("Successfully registered");
    }
}

public class Main {
    public static void main(String[] args) {
        AgeValidator validator = new AgeValidator();

        try {
            validator.validate(-7);
        } catch (InvalidAge e) {
            System.out.println(e.getMessage());
        }
    }
}
