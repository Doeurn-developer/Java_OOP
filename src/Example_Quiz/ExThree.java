package Example_Quiz;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ExThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String newStudent;
        Map<Integer, String> classRoster = new HashMap<>();
        do {
            System.out.print("Student Name: ");
            newStudent = input.nextLine();
            if (!newStudent.equals("")) {
                System.out.print("Student ID :");
                Integer newID = input.nextInt();
                classRoster.put(newID, newStudent);
                input.nextLine();
            }
        }while(!newStudent.equals(""));
        input.close();
        System.out.println("\nclass roster");
        for(Map.Entry<Integer, String> student : classRoster.entrySet()) {
          System.out.println(student.getValue() + "'s ID: " + student.getKey());
        }
        System.out.println("Number of student in roster : " +classRoster.size());
    }
}
