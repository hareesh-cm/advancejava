package genericpack;

public class GenericsType <T> {

	public static void main(String[] args) {
		private T t;
		public T get() {
			return this.t;
		}
		public void set(T t) {
			this.t=t1;
			GenericsType<String>type=new GenericsType<>();
			type.set("bini");
			System.out.println(type.get());
			GenericsType<Integer>type2=new GenericsType<>();
			type2.set(10);
			System.out.println(type2.get());
		

	}

}
