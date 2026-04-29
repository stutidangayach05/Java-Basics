import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the no of liters to fill the tank");
        float diesel=sc.nextFloat();

        if(diesel<=0){
            System.out.println(diesel + " is an Invalid Input");
            return;
        }
        System.out.println("enter the distance covered");
        float dist=sc.nextFloat();

        if(dist<=0){
            System.out.println(dist + " is an Invalid Input");
            return;
        }
        float litersPer100Km = (diesel / dist) * 100;

        float miles=0.6214f*dist;
        float gallons=0.2642f*diesel;

        float milesPerGallon = miles / gallons;


        System.out.println("Liters/100KM");
        System.out.printf("%.2f", litersPer100Km);

        System.out.println("Miles/gallons");
        System.out.printf("%.2f", milesPerGallon);

        sc.close();
    }
} 