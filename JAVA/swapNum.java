import java.util.*;
public class swapNum {

    public static void Swap(int a , int b) {
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("Values After Reversing :");
        System.out.println("A : "+ a);
        System.out.print("B : "+ b);
    }
public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the value of ");
    System.out.print("A : ");
    int A = in.nextInt();
    System.out.print("B : ");
    int B = in.nextInt();
    Swap(A,B);
}    
}