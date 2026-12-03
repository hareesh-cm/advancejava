package collectionpack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable <Student> {
	String name;
	int age ;
	int id;

public Student(String name, int age, int id) {

		this.name = name;
		this.age = age;
		this.id = id;
	}







@Override
public int compareTo(Student st) {

	if (age==st.age) 
		return 0;
	else if (age>st.age) 
		return 1;
	else
		return -1;
				
}}
	public class ComparableDemo {
		public static void main(String []args) {
			List<Student>students=new ArrayList<Student>();
			students.add(new Student ("anjali",12,103));
			students.add(new Student ("hari",14,120));
			students.add(new Student ("hema",17,107));
			students.add(new Student ("charlie",16,105));
			
				Collections.sort(students);
				for (Student s:students) {
					Sys
				}
	}
}
