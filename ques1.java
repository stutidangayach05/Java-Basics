import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the no of pizzas bought:");
        int pizzas=sc.nextInt();
        
        System.out.println("Enter the no of puffs bought:");
        int puffs=sc.nextInt();

        System.out.println("Enter the no of cool drinks bought:");
        int coldDrinks=sc.nextInt();

        int totalPrice=(pizzas* 100) + (puffs * 20) + (coldDrinks * 10);

        System.out.println("Bill Details");
        System.out.println();
        System.out.println("No of pizzas:" + pizzas);
        System.out.println("No of puffs:" + puffs);
        System.out.println("No of cooldrinks:"+ coldDrinks);

        System.out.println("Total price=" + totalPrice);
        System.out.println("ENJOY THE SHOW!!!");
        sc.close();
    }
}