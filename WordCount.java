package Regular_Expression;

import java.util.regex.*;

public class WordCount {
    public static void main(String[] args) {
        String text = "I am  a Java developer";

        // Pattern for words: \S+ means 1 or more non-whitespace characters
        Pattern pattern = Pattern.compile("\\S+");
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        while (matcher.find()) {
            count++;
        }

        System.out.println("Number of words: " + count);
    }
}

