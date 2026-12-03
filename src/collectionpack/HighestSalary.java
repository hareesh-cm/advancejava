package collectionpack;
import java.util.*;
import java.util.stream.Collectors;

		
		

		public class HighestSalary {
		    public static void main(String[] args) {
		        List<Integer> salaries = Arrays.asList(45000, 60000, 75000, 50000, 90000);

		        List<Integer> sortedDistinct = salaries.stream()
		                                               .distinct()
		                                               .sorted(Comparator.reverseOrder())
		                                               .collect(Collectors.toList());

		        if (sortedDistinct.size() >= 2) {
		            System.out.println("Second Highest Salary: " + sortedDistinct.get(1));
		        } else {
		            System.out.println("No second highest salary found.");
		        }
		    }
		}


