package oop;
import java.util.Scanner;

public class TotalCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        double quantity = sc.nextInt();

        System.out.print("Enter price per item: ");
        double price = sc.nextDouble();

        double totalCost = quantity * price;

        System.out.println(totalCost);
      
    }
}