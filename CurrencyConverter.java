package oop;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in USD: ");
        double usd = sc.nextDouble();

        System.out.print("Enter exchange rate: ");
        double rate = sc.nextDouble();

        double convertedAmount = usd * rate;

        System.out.println(convertedAmount);
        
    }
}