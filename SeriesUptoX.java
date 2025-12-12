import java.util.Scanner;

public class SeriesUptoX {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("please enter the value of x ");
        int x=s.nextInt();
      atoxSeries(x);
    }
    //    With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]
//
//    Output: (examples)
//            1) input a = 1, then output : 1
//            2) input a = 2, then output : 1, 3
//            3) input a = 3, then output : 1, 3, 5
//            4) input a = 4, then output : 1, 3, 5, 7
//
    public static void atoxSeries(int x){
        int currentodd=1;
        for (int i = 0; i <x ; i++) {
            System.out.print(currentodd+",");
            currentodd+=2;
        }
        System.out.println("------------------------------------");
    }
}
