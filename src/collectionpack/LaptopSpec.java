package collectionpack;

class Laptop implements Comparable<Laptop> {
	int id;
	String brand;
	int ram;
	double price;

	public Laptop(int id, String brand, int ram, double price) {
		super();
		this.id = id;
		this.brand = brand;
		this.ram = ram;
		this.price = price;
	}

	@Override
	public int compareTo(Laptop o) {
		if (this.ram == o.ram) {
			if (this.price > o.price)
				return 1;
			else if (this.price < o.price)
				return -1;
			else
				return 0;
		}

	}

}

public class LaptopSpec {

	public static void main(String[] args) {
	List<Laptop>lap=new ArrayList<Laptop>();
	 lap.add(new Laptop(01, "HP", 8, 29000));
     lap.add(new Laptop(02, "Dell", 8, 39000));
     lap.add(new Laptop(03, "Lenovo", 4, 25000));
     lap.add(new Laptop(04, "Apple", 16, 59000));
     lap.add(new Laptop(07, "Asus", 12, 49000));
     Collections.sort(lap, Collections.reverseOrder());
     for(Laptop laptop: lap) {
         System.out.println("id :"+laptop.id+" Brand :"+laptop.brand+" Ram :"+laptop.ram+" Price :"+laptop.p
     }
 }
}
