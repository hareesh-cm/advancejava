package enumpackage;

public class VarargsExample {

	public static void main(int...numbers) {
		for (int num:numbers) {
			System.out.println(num+"");
		}
		System.out.println();
	}
	public static void main(String[]args) {
		printNumbers(123);
		printNumbers(10,20,30,40,50,60,70);
		
	}
}
