package genericpack;

public class GenericOldStyle {

	
		private object t;
		public object get() {
			return t;
		}
		public void set (object t) {
			this.t;
		}
		public static void main(String[] args) {
		
			GenericOldStyle type=new GenericOldStyle();
			type.set("bini");
			String str=(String)type.get();
			
		System.out.println(str);
		type.set(30);
		String str=
		System.out.println();
		}}