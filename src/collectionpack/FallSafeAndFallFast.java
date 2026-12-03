package collectionpack;

import java.util.ArrayList;
//import java.util.Iterator;
import java.util.List;
//import java.util.concurrent.CopyOnArrayList;

public class FallSafeAndFallFast {

	public static void main(String[] args) {
	//	CopyOnArrayList<String> courses = new CopyOnArrayList<String>();
		List<String>courses=new ArrayList<String>();
		courses.add("java");
		courses.add("spring");
		courses.add("springboot");

		courses.add("Hibernate");
		for (String s : courses) {
			if (s.equals("Hibernate")) {
				courses.remove(s);

			}
		}

		System.out.println(courses);
	}
}
