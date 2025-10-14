package Regular_Expression;

import java.util.regex.*;;

public class no_word_character {
	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("\\W");
		Matcher matcher = pattern.matcher("abc!@1231234io!@#$%^&");
		while(matcher.find()) System.out.print(matcher.group() + " ");
		// Output: ! @

	}

}
