import java.util.*;
 public class fibonacciSerie {

    public static void fibonacci(int num){
        int val1 =0;
        int val2 = 1;
        int sum = 0;
        System.out.println("\nYOUR SERIES IS HERE !!!!");
        for(int i = 1; i <= num; i++){
            System.out.print(val1+ " ");
            sum = val1 + val2;
            val1 = val2;
            val2 = sum;
        }
    }
 
    public static void main(String[] args) {
        
        System.out.println("LET'S HAVE YOUR FIBONACCI SERIES!!!!");
        System.out.print("Enter a number of your choice : ");
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        fibonacci(num);


    }
 }