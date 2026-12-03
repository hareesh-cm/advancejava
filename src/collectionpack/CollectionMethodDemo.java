package collectionpack;


import java.util.*;
public class CollectionMethodDemo {

	public static void main(String[] args) {
	List<String>list=new ArrayList<>();
	list.add("java");
	list.add("JSP");
	list.add("phython");
	list.add("JAVA");
	System.out.println();
	System.out.println();
	list.remove("java");
	System.out.println();
	System.out.println("contains jsp?"+list.contains("jsp"));
	System.out.println("elements at index 1:"+list.get(1));
	System.out.println("element index 3:"+list);
	// Sorting list using Collections
	Collections.sort(list);
	System.out.println("Sorted List: " + list);
	// Reverse the list
	Collections.reverse(list);
	System.out.println("Reversed List: " + list);

	// Set - No duplicates, no index access
	Set<String> set = new HashSet<String>();
	set.add("Java");
	set.add("Spring");
	set.add("Jsp");
	set.add("Java"); // ignored, duplicate
	System.out.println("\nSet: " + set);
	set.remove("Jsp");
	System.out.println("After removing Jsp: " + set);
	System.out.println("Contains Spring? " + set.contains("Spring"));
	// 3 Map - Key-Value pairs
	Map<Integer, String> map = new HashMap<>();
	map.put(101, "Java");
	map.put(102, "Python");
	map.put(103, "C++");
	map.put(101, "Kotlin"); // Overwrites value for key 101
	System.out.println("\nMap: " + map);

	System.out.println("Value for key 102: " + map.get(102));
	map.remove(103);
	System.out.println("After removing key 103: " + map);
	System.out.println("Map Keys: " + map.keySet());
	System.out.println("Map Values: " + map.values());
	}
	
	
	
	}


