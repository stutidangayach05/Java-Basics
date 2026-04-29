import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the no of students placed in CSE:");
        int a=sc.nextInt();
        if(a<0){
            System.out.println("Input is Invalid");
            return;
        }
        System.out.println("Enter the no of students placed in ECE:");
        int b=sc.nextInt();
        if(b<0){
            System.out.println("Input is Invalid");
            return;
        }
        System.out.println("Enter the no of students placed in MECH:");
        int c=sc.nextInt();
        if(c<0){
            System.out.println("Input is Invalid");
            return;
        }
        if(a==b && b==c && c==a){
            System.out.println("None of the department has got the highest placement");
            return;
        }
        else if(a==b && a>c){
            System.out.println("Highest placement");
            System.out.println("CSE");
            System.out.println("ECE");
        }
        else if(b==c && b>a){
            System.out.println("Highest placement");
            System.out.println("ECE");
            System.out.println("MECH");
        }
        else if(a==c && a>b){
            System.out.println("Highest placement");
            System.out.println("CSE");
            System.out.println("MECH");
        }
        else if(a>b && a>c){
            System.out.println("Highest placement");
            System.out.println("CSE");
        }
        else if(b>c){
            System.out.println("Highest placement");
            System.out.println("ECE");
        }
        else{
            System.out.println("Highest placement");
            System.out.println("MECH");
        }
    }
}