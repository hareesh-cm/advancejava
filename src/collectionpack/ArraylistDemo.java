package collectionpack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArraylistDemo {

	public static void main(String[] args) {
		List<String>lst=new ArrayList<String>();
		lst.add("java");
		lst.add("LUMINAR");
		lst.add("technolab");
		
		System.out.println(lst);
		List<String>list=new ArrayList<String>();
		list.add("android");
		
		list.add("flutter");
		
		list.add("kochi");
		lst.addAll(list);
		
		System.out.println("android");
		lst.remove(3);
		System.out.println(lst);

	}

}
