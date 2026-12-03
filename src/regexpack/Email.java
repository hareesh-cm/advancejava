package regexpack;

import java.util.regex.Pattern;

public class Email {

	public static void main(String[] args) {
		String email = "username@domain.com";
		String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
		boolean isValid = Pattern.compile(regex).matcher(email).matches();
		System.out.println(isValid); // true if valid


	}

}
