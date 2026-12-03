package collectionpack;

import java.util.ArrayList;

public class Employee {
int empno;
String name;
int age;
public Employee(int empno, String name, int age) {
	this.empno = empno;
	this.name = name;
	this.age = age;
}

}
class AgeComparator implements Comparator<Employee>{
	public int compare(Employee e1,Employee e2) {
		if (el.age==e2.age)
			return 0;
		else if (el.age>e2.age)
			return 1;
		else 
			return -1;
		
	}
}
public int compare(Employee e1,Employee e2) {
	return e1.namecompareTo(e2.name);
	
}
}
public class ComparatorDemo{
	public Static void main(String[]args) {
		ArrayList<Employee>al=new ArrayList<employee>();
		al.add(new Employee(114,"devu",25));
		al.add(new Employee(105,"devu",26));
		al.add(new Employee(108,"devu",24));
		System.out.println("sorting by age....");
		Collections.sort(al,new AgeComparator());
		
		 System.out.println("Sorting by Name...");

	        Collections.sort(al, new NameComparator());
	        for (Employee emp : al) {
	            System.out.println(emp.empno + " " + emp.name + " " + emp.age);
	        }

	        System.out.println("sorting by age...");

	        Collections.sort(al, new AgeComparator());
	        for (Employee emp : al) {
	            System.out.println(emp.empno + " " + emp.name + " " + emp.age);
	        }
	    }
	
		
	}
