import java.util.*;
public class factorial {
    public static void factorialfunc(int num) {
        int cal = 1;
        System.out.println("\nHERE IS THE FACTORIAL OF "+ num);
        for(int i = 1; i <= num; i++){
            cal *= i;
            System.out.print(i+"*");
        }
        System.out.println(" = "+cal);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your number for factorial : ");
        int num = in.nextInt();
        factorialfunc(num);


    }
}
