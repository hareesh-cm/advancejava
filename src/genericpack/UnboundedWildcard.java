package genericpack;

import java.util.ArrayList;
import java.util.List;

public class UnboundedWildcard {

    private static void printList(List<?> list) {
        System.out.println(list);
    }

    public static void main(String[] args) {
        //Integer List
        List<Integer> intList = new ArrayList();
        intList.add(10);
        intList.add(20);

        printList(intList);

        //Double list
        List<Double> doubleList = new ArrayList();
        doubleList.add(13.2);
        doubleList.add(15.6);

        printList(doubleList);
    }
}