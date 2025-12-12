import java.util.Scanner;

public class LessThanXSeries {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("please enter the value of x ");
        int x=s.nextInt();
        AtoXseriesless(x);
    }
//  Problem-3: With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]
//
//    Output: (examples)
//            1) input a = 1, then output : 1
//            2) input a = 2, then output : 1
//            3) input a = 3, then output : 1, 3, 5
//            4) input a = 4, then output : 1, 3, 5
//            5) input a = 5, then output : 1, 3, 5, 7, 9
//            6) input a = 6, then output : 1, 3, 5, 7, 9

    public static void AtoXseriesless(int x){
        int OddNumber=1;
        for (int i = 0; i <=x ; i++) {
            System.out.print( OddNumber+",");
            OddNumber+=2;
        }
        System.out.println("-----------------------------------");
    }
}
