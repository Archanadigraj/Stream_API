package Regular_Expression;
import java.util.regex.*;

public class DotExample {
    public static void main(String[] args) {
        String text = "abc a1c a.c  a archana";
        Pattern pattern = Pattern.compile("a.c");
        Matcher matcher = pattern.matcher(text);
        while(matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
// Output: abc a1c a.c arc
