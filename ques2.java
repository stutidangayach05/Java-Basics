import java.util.Scanner;

public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        if(n<0){
            System.out.println("invalid input");
        }
        else{
            int copy=n;
            int reverse=0;
            while(n>0){
                int lastDigit=n%10;
                reverse=reverse*10+ lastDigit;
                n=n/10;
            }   
            if(reverse==copy){
                System.out.println("palindrome");
            }
            else{
                System.out.println("not palindrome");
            }
        }
        sc.close();
    }
}