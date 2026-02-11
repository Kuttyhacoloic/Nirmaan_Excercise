package divisha;
import java.util.*;
public class BankingApp {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        BankingApplication account = new BankingApplication("Divisha",
	        		1008905423,
	                "divi123",
	                4321,
	                5000,
	                "ABCDE1234F",
	                "123412341234",
	                "divisha@gmail.com",
	                "9876543210",
	                true);
	               
	        

	        BankingService service = new BankingService();
	        
	        System.out.println("     WELCOME TO POJO BANK APP     ");
	      

	        System.out.print("Enter Password: ");
	        String password = sc.nextLine();

	        System.out.print("Enter PIN: ");
	        int pin = sc.nextInt();

	        if (!service.VerifyLogin(account, password, pin)) {
	            System.out.println("❌ Invalid Login");
	            return;
	        }

	        if (!service.VerifyKYC(account)) {
	            System.out.println("❌ KYC Not Verified");
	            return;
	        }

	        boolean run = true;

	        while (run) {

	            System.out.println("1. Deposit");
	            System.out.println("2. Withdraw");
	            System.out.println("3. Check Balance");
	            System.out.println("4. Exit");
	            System.out.print("Choose option: ");

	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter amount: ");
	                    service.Deposite(account, sc.nextDouble());
	                    break;

	                case 2:
	                    System.out.print("Enter amount: ");
	                    service.Withdraw(account, sc.nextDouble());
	                    break;

	                case 3:
	                    service.CheckBalance(account);
	                    break;

	                case 4:
	                    run = false;
	                    System.out.println(" Thank you for banking with us!");
	                    break;

	                default:
	                    System.out.println("Invalid option!");
	            }
	        }

	        sc.close();
	    }
	}


