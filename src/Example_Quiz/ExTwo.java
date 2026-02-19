package Example_Quiz;

import java.util.ArrayList;
import java.util.Random;

public class ExTwo {
    static int pick;

    public static int sumEven(ArrayList<Integer> arr) {
        int total = 0;
        ArrayList<Integer> even = new ArrayList<>();
        for  (int integer : arr) {
            if (integer % 2 == 0) {
                total += integer;
                even.add(integer);
            }
        }
        System.out.println("Even number : " + even.toString());
        return total;
    }

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        Random rand = new Random();
        for (int j = 0; j < 4; j++) {
            pick = rand.nextInt(100);
            al.add(pick);
        }
        System.out.println("Contents of al : " + al);
        System.out.println("Total of even : " + sumEven(al));
    }

}
