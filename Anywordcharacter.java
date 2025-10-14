package Regular_Expression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Anywordcharacter {
	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("\\w+");
		Matcher matcher = pattern.matcher("abc 123 _test");
		while(matcher.find()) System.out.println(matcher.group());
		// Output: abc, 123, _test
	}

}
