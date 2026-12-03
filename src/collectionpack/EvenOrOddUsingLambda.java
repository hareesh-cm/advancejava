package collectionpack;

import java.util.Scanner;

interface EvenOrOdd {
//  int check(int n);
    
    boolean find(int num);
}

public class EvenOrOddUsingLambda {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        System.out.println("Enter a number");
        EvenOrOdd evenOrOdd = (n) -> num % 2 == 0;
        If(evenOrOdd.find(num)){
        	System.out.println();
        }
    }
}
