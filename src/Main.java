//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

               int balance = 5000;
                System.out.println("1 Check Balance");
                System.out.println("2 Deposit");
                System.out.println("3 Withdraw");
                System.out.println("4 Transfer");
                System.out.println("5 Exit");

                System.out.print("Enter your choice: ");
                int choice = input.nextInt();

                if (choice == 1) {

                    System.out.println("Balance = " + balance + " EGP");

                } else if (choice == 2) {

                    System.out.print("Enter deposit amount: ");
                    double amount = input.nextDouble();

                    balance = balance + amount;

                    System.out.println("New Balance = " + balance + " EGP");

                } else if (choice == 3) {

                    System.out.print("Enter withdraw amount: ");
                    double amount = input.nextDouble();

                    if (amount > balance) {

                        System.out.println("Insufficient Balance");

                    } else {

                        balance = balance - amount;

                        System.out.println("New Balance = " + balance + " EGP");

                    }

                } else if (choice == 4) {

                    System.out.print("Enter transfer amount: ");
                    double amount = input.nextDouble();

                    if (amount > balance) {

                        System.out.println("Insufficient Balance");

                    } else {

                        balance = balance - amount;

                        System.out.println("New Balance = " + balance + " EGP");

                    }

                } else if (choice == 5) {

                    System.out.println("Thank you for using our banking system.");

                } else {

                    System.out.println("Invalid Option");

                }

                input.close();
            }
        }


