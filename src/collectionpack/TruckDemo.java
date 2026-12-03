package collectionpack;

import java.util.*;

class Truck {
	private String tname;
	private int tno;
	private int capacity;

	public Truck(String tname, int tno, int capacity) {
		super();
		this.tname = tname;
		this.tno = tno;
		this.capacity = capacity;
	}

	public String getTname() {
		return tname;
	}

	public int getTno() {
		return tno;
	}

	public int getCapacity() {
		return capacity;
	}

}

class Driver {
	private String dname;
	private int exp;
	private int age;
	private int salary;
	private Truck truck;

	public Driver(String dname, int exp, int age, int salary, Truck truck) {
		super();
		this.dname = dname;
		this.exp = exp;
		this.age = age;
		this.salary = salary;
		this.truck = truck;
	}

	public String getDname() {
		return dname;
	}

	public int getExp() {
		return exp;
	}

	public int getAge() {
		return age;
	}

	public int getSalary() {
		return salary;
	}

	public Truck getTruck() {
		return truck;
	}

}

public class TruckDemo {

	public static void main(String[] args) {
		ArrayList<Driver> drivers = new ArrayList<Driver>();

		Truck t1 = new Truck("Tata", 101, 15);
		Truck t2 = new Truck("Volvo", 102, 25);
		Truck t3 = new Truck("Ashok Leyland", 103, 20);

		drivers.add(new Driver("Rahul", 5, 30, 35000, t1));
		drivers.add(new Driver("Arun", 12, 40, 50000, t2));
		drivers.add(new Driver("Vishnu", 8, 35, 42000, t3));

		drivers.sort((d1, d2) -> Integer.compare(d2.getExp(), d1.getExp()));

		for (Driver d : drivers) {
			System.out.println("Driver Name : " + d.getDname());
			System.out.println("Experience : " + d.getExp() + " years");
			System.out.println("Age : " + d.getAge());
			System.out.println("Salary : " + d.getSalary());
			System.out.println("Truck : " + d.getTruck().getTname());
			System.out.println("----------------------------");

		}

	}

}