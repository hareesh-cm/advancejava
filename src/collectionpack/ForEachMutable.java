package collectionpack;

	

	import java.util.List;
	import java.util.ArrayList;

	public class ForEachMutable {
	    public static void main(String[] args) {
	        List<StringBuilder> lst = new ArrayList<StringBuilder>();
	        lst.add(new StringBuilder("Java"));
	        lst.add(new StringBuilder("Luminar"));
	        lst.add(new StringBuilder("Technolab"));
	        System.out.println(lst);  // [Java, Luminar, Technolab]
	        
	        for (StringBuilder sb : lst) {
	            sb.append("kochi");   // can modify "mutable" objects
	        }
	        System.out.println(lst);  // [Javakochi, Luminarkochi, technolgieskochi]
	    }
	}