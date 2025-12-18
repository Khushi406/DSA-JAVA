import java.util.*;
public class primeNum {
    public static int prime(int n) {
        int count = 0;
        if(n <= 1) return 1;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                count++ ;
            }
        } return count >= 1? 1:0;
        
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Let's check weather he given number is Prime or Not!!!");
        System.out.print("Enter your Number : ");
        int num = in.nextInt();
        int count1 = prime(num);
        if(count1 == 0){
            System.out.print(num+" is a prime number");
        }
        else{
            System.out.println(num+" is not a prime number");
        }

        
    }
}

// Time Complexity : $O(\sqrt{n})$