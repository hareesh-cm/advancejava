package genericpack;


public class Generics<T> {   // <-- make this class generic
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public class GenericsBounds {

        // Method to check equality using generics
        public static <T> boolean checkEquals(Generics<T> g1, Generics<T> g2) {
            return g1.get().equals(g2.get());
        }

        // Method to compare values using Comparable bound
        public static <T extends Comparable<T>> int compare(T t1, T t2) {
            return t1.compareTo(t2);
        }
    }


	public static void main(String[] args) {
		
		    Generics<String> g1 = new Generics<>();
		    g1.set("Bini");

		    Generics<String> g2 = new Generics<>();
		    g2.set("bini");

		    boolean check = GenericsBounds.<String>checkEquals(g1, g2);
		    System.out.println(check);

		    //above statement can be written simply as
		    check = GenericsBounds.checkEquals(g1, g2);
		    System.out.println(check);

		    System.out.println(GenericsBounds.compare("bini","bini")); // if equals =0
		    System.out.println(GenericsBounds.compare("bini","Bini")); // lexicographically greater +
		    System.out.println(GenericsBounds.compare("bini","anu")); //lexicographically
		}
		}
	