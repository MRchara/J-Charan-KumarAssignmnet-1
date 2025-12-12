import java.util.Scanner;

public class OddNumberSeries {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("please enter the value of x ");
        int x=s.nextInt();

//        Problem-1: Create a small calculator which performs operations such as Addition, Subtraction, Multiplication and Division using class.
//        Calculator inputs :> ‘a’, ‘b’ and ‘type of operation’
//        Datatype :> ‘a’ = double, ‘b’ = double, ‘type of operation’ = string
        System.out.println("please enter the value of a ");
        double a = s.nextDouble();
        System.out.println("please enter the value of b" );
        double b = s.nextDouble();
        System.out.println("please enter the operator");
        String Operation = s.next();
        double result=0;

        if(Operation.equals("sum")) {
            result= a+b;

        } else if (Operation.equals("mul")) {
            result= a*b;

        } else if (Operation.equals("Subscaration")) {
            result= a-b;

        } else if (Operation.equals("Division")) {
            if (b==0){
                System.out.println("Divison By Zero is Error");
                return;
            }
            result=a/b;

        }else {
            System.out.println("Not found operation");
        }
        System.out.println(result);
    }
    }

