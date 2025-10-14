package Regular_Expression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Anydigit
{public static void main(String[] args) {
	Pattern pattern = Pattern.compile("\\d\\d");
	Matcher matcher = pattern.matcher("12 34 567");
	while(matcher.find()) {
	    System.out.println(matcher.group());
	}
	// Output: 12, 34, 56

}

}
