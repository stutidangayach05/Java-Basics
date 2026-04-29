import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of ticket:");
        int n=sc.nextInt();
        
        if(n<5 || n>40){
            System.out.println("Minimum of 5 and Maximum of 40 Tickets");
            return;
        }
        System.out.println("Do you want refreshment:");
        char refreshment = sc.next().charAt(0);

        System.out.println("Do you have coupon code:");
        char coupon = sc.next().charAt(0);

        System.out.println("Enter the circle:");
        char circle = sc.next().charAt(0);

        double totalCost=0;


        if(circle=='k'){
            totalCost+=n*75;
        }
        else if(circle=='q'){
            totalCost+=n*150;
        }
        else{
            System.out.println("Invalid Input");
            return;
        }

        if(n>20){
            totalCost= totalCost-(0.1*totalCost);
        }

        if(coupon=='y'){
            totalCost= totalCost-(0.02*totalCost);
        }

        if(refreshment=='y'){
            totalCost+=(n*50);
        }
        System.out.printf("Ticket cost:%.2f" , totalCost);
        sc.close();
    }
}