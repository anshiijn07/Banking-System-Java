package bankacc;

import java.util.Scanner;

public class Accopen {
    static Scanner scan = new Scanner(System.in);
    static String name;
    static int accno;
    static float balance;
    static float amount;
    //FUNC FOR CREATE ACC
    static void openaccount(){
        System.out.print("Enter your name :");
        name=scan.nextLine();
        System.out.print("Enter your account number : ");
        accno = scan.nextInt();
        System.out.print("Enter your Balance : ");
        balance = scan.nextFloat();
    }
    //FUNC FOR DISPLAY YOUR DETAILS
    static void displayInfo(){
        System.out.println("Name : " + name);
        System.out.println("Account number : " + accno);
        System.out.println("Balance : " + balance);
    }
    //FUNC for deposit
    static void deposit() {
        System.out.print("How much money you want to deposit :");
        amount = scan.nextFloat();
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount you deposit : " + amount);
            System.out.println("Your total balance is: " + balance);
        }else{
            System.out.println("Invalid amount");
        }
    }
    //FUNC for withdraw
    static void withdraw(){
        System.out.print("How much money you want to withdraw :");
        amount = scan.nextFloat();
        if(amount>0 && amount<=balance) {
            balance -= amount;
            System.out.println("Amount you withdraw : " + amount);
            System.out.println("Your total balance is: " + balance);
        }else{
            System.out.println("Invalid amount");
        }
    }

    public static void main(String[] args) {
     openaccount();
     displayInfo();
     String choice;
     String makechoice;
     System.out.println("Do you want to withdraw or deposit money?");
     makechoice = scan.next();
        if(makechoice.equalsIgnoreCase("yes")) {
            System.out.println("Deposit or Withdraw? if both then type deposit and withdraw!");
            choice = scan.nextLine();
            if (choice.equalsIgnoreCase("Deposit and withdraw")) {
                deposit();
                withdraw();
            }else if (choice.equalsIgnoreCase("Deposit")) {
                    deposit();
                } else if (choice.equalsIgnoreCase("Withdraw")) {
                withdraw();
            }else {
                System.out.println("Invalid choice");
            }
            }
    }
}
