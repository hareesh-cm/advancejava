package regexpack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExDemo {

	public static void main(String[] args) {
		String text = "Date: 08-04-2026";
		String regex = "(\\d{2})-(\\d{2})-(\\d{4})";
		Matcher matcher = Pattern.compile(regex).matcher(text);
		if (matcher.find()) {
		System.out.println(matcher.group()); // same as group(0) -> 08-04-2026
		System.out.println(matcher.group(0)); // full match -> 08-04-2026
		System.out.println(matcher.group(1)); // first group (day) -> 08
		System.out.println(matcher.group(2)); // second group (month) -> 04
		System.out.println(matcher.group(3)); // third group (year) -> 2026
		}
		}

	}


