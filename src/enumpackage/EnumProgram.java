package enumpackage;
import java.util.Scanner;


	
		public class EnumProgram {
			public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);
		        AccountType aType;
		        char choice;

		        do {
		            System.out.println("ACCOUNT TYPE\n================================");

		            System.out.println("1. SAVINGS");
		            System.out.println("2. CURRENT");
		            System.out.println("3. CREDIT");
		            System.out.println("4. EXIT");
		            System.out.println("what is your account type? 1 or 2 or 3..?");
		            int ac = sc.nextInt();

		            switch (ac) {
		                case 1:
		                    aType = new AccountType(Account.SAVINGS);

	}

}
