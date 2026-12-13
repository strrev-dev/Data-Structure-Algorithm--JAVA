import java.util.ArrayList;

public class OperationsOnArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> List = new ArrayList<>();

        // add operation
        List.add(1);
        List.add(2);
        List.add(3);
        List.add(4);
        List.add(1,9); /// this takes O(n) time

        System.out.println("Array list are : " + List);

        // Get operation

        int element = List.get(1);
        System.out.println("Index value  is : " + element);

        //Remove the element at index

//        List.remove(3);
//        System.out.println("New Array list are : " + List);

        // Set element at index

        List.set(3, 10);
        System.out.println("New Array list are : " + List);

        // contain operation
        System.out.println(List.contains(9));
        System.out.print("Index value of 9 is : " + List.indexOf(9));

    }
}
