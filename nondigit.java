package Regular_Expression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class nondigit {
	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("\\D");
		Matcher matcher = pattern.matcher("A1#b2");
		while(matcher.find()) {
		    System.out.print(matcher.group() + " ");
		}
		// Output: A # b

	}

}
