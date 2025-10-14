package Regular_Expression;

import java.util.regex.*;

public class RegexExample {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("[a-z]+"); // one or more lowercase letters
        Matcher matcher = pattern.matcher("hello123");

        if (matcher.find()) {
            System.out.println("Match found: " + matcher.group());
        } else {
            System.out.println("No match found");
        }
        validatemail();
    }
    public static void validatemail() {
    	String email = "test@gmail.com";
    	boolean isValid = Pattern.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$", email);
    	System.out.println(isValid ? "Valid Email" : "Invalid Email"+email);
    }
}
