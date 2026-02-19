package Example_Quiz;

public class ExOne {
    public static void main(String[] args) {
        int[] integerArray = {1, 1, 2, 3, 5, 8};
        System.out.println("All Element");

//   Output all array
        for (int i = 0; i < integerArray.length; i++) {
            System.out.println("Index : " + i + "-value :" + integerArray[i]);
        }
        System.out.println("\n\n Odd Element");
//        Odd number
        for(int i =0 ; i<integerArray.length;i++){
            if(integerArray[i] % 2 != 0){
                System.out.println("Index : " + i + "-Value :" +integerArray[i]);
            }
        }
    }
}
