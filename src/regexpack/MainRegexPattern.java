package regexpack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainRegexPattern {

	public static void main(String[] args) {
		boolean flagOne = Pattern.matches("cat|dog", "cat");
		boolean flagTwo = Pattern.matches("dat|dog", "cow");
		String pattern = ".*park.*";
		String content = "this is neha from technopark";
		boolean flagThree = Pattern.matches(pattern, content);
		String patternOne = "^hello.*";
		boolean flagFour = Pattern.matches(patternOne, "helloworld");
		System.out.println(flagOne);
		System.out.println(flagTwo);
		System.out.println(flagThree);
		System.out.println(flagFour);

		System.out.println("metacharacters d...."); // d means digit
		System.out.println(Pattern.matches("\\d", "a"));// false (non-digit)
		System.out.println(Pattern.matches("\\d", "1"));// true (digit and comes once)
		System.out.println("metacharacters D....");// D means non-digit
		System.out.println(Pattern.matches("\\D", "1"));// false (digit)
		System.out.println(Pattern.matches("\\D", "m"));// true
		System.out.println(" ");

		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "arun32"));// true
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "january2025"));// false (more than 6 char)
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "JA2Uk2"));// true
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "arun$2"));// false ($ is not matched)
		
		System.out.println("by character classes and quantifiers ...");  
		System.out.println(Pattern.matches("^[6-9]\\d{9}$", "9953038949"));//true  
		System.out.println(Pattern.matches("[6789][0-9]{9}", "9953038949"));//true  
		System.out.println(Pattern.matches("[6789][0-9]{9}", "99530389490"));//false (11 characters)  
		System.out.println(Pattern.matches("[6789][0-9]{9}", "5953038949"));//false (starts from 5)  
		System.out.println(Pattern.matches("[6789][0-9]{9}", "8853038949"));//true
		
		Matcher match=Pattern.compile("\\d+").matcher("the price is 120 after offer it will be 80");
				while (match.find()) {
					System.out.println("match found:"+match.group());
				}
	}

}
