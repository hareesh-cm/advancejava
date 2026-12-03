package collectionpack;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class RemoveSpecial {

	public static void main(String[] args) {
		String sentence = "MESSI@ THE* GOAT!@.";

		StringTokenizer st = new StringTokenizer(sentence, " ");
		ArrayList<String> cleanedTokens = new ArrayList<>();
		while (st.hasMoreTokens()) {
			String token = st.nextToken();
			StringBuilder cleanedToken = new StringBuilder();

			for (int i = 0; i < token.length(); i++) {
				char ch = token.charAt(i);

				if (Character.isLetterOrDigit(ch)) {
					cleanedToken.append(ch);
				}
			}

			cleanedTokens.add(cleanedToken.toString());
		}

		System.out.println("Original: " + sentence);
		System.out.print("Cleaned: ");
		for (String word : cleanedTokens) {
			System.out.print(word + " ");
		}
	}
}