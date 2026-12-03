package collectionpack;

import java.util.*;

public class RatingSorting {
    public static void main(String[] args) {
        // List of Float wrapper class objects
        List<Float> ratings = new ArrayList<>();
        ratings.add(8.5f);
        ratings.add(7.2f);
        ratings.add(9.0f);
        ratings.add(8.8f);
        ratings.add(5.0f);

        // Sorting from higher to lower
        Collections.sort(ratings, Collections.reverseOrder());
        System.out.println("Ratings (Higher to Lower): " + ratings);

        // Alternative using List.sort() with Float.compare
       // ratings.sort((a, b) -> Float.compare(b, a));
       // System.out.println("Ratings (Higher to Lower with List.sort): " + ratings);
    }
}
