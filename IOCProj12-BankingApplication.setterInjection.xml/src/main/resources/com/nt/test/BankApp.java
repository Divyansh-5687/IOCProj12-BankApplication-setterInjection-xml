// File: com/ssp/bank/BankApp.ja

import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ssp.bank.Customer;

public class BankApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("com/nt/cfgs/ApplicationContext.xml");

        Customer customer = (Customer) context.getBean("customer");

        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== Banking Application =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Customer Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = scanner.nextDouble();
                    customer.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double wd = scanner.nextDouble();
                    customer.withdraw(wd);
                    break;
                case 3:
                    customer.checkBalance();
                    break;
                case 4:
                    customer.displayCustomerDetails();
                    break;
                case 5:
                    System.out.println("Thank you for using the Banking Application!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        scanner.close();
        ((ClassPathXmlApplicationContext) context).close();
    }
}

