package collectionpack;


	import java.util.ArrayList;
	import java.util.Collection;
	import java.util.Collections;
	import java.util.List;
	public class SortArrayList {
	    
	    public static void main(String[] args) {
	        List<String> myList = new ArrayList<String>();
	        myList.add("JAVA");
	        myList.add("JSP");
	        myList.add("STRUTS");
	        myList.add("HIBERNATE");
	        myList.add("JSP");
	        myList.add("JAVA");
	        
	        System.out.println(myList);
	        System.out.println("Sort the list A- Z");

	        Collections.sort(myList); // sort A-Z
	        System.out.println(myList);
	        System.out.println("Sort the list Z - A");
	        Collections.sort(myList, Collections.reverseOrder()); // sort Z- A
	        System.out.println(myList);
	}

}
