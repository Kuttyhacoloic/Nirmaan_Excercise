package divisha;

public class BankingService {
	
		NotificationService notify =new NotificationService(); // multi threads
		
		public boolean VerifyLogin(BankingApplication acc,String password,int pin) 
		{
		boolean isverifylogin=acc.getPassword().equals(password) && acc.getPin()==pin;
		return isverifylogin;
		}
		
		public boolean VerifyKYC(BankingApplication acc)
		{
			return acc.isKycverification();
		}
		public void Deposite(BankingApplication acc,double amount) 
		{
			acc.setBalance(acc.getBalance()+amount);
			
			String Message="Rs."+amount+ " Deposited Successfully. Your Balance is Rs."+acc.getBalance();
			
			notify.SendSMS(acc.getMobileno(), Message);
			notify.SendEmail(acc.getEmail(), Message);
		}
		
		public void Withdraw(BankingApplication acc,double amount) 
		{
			 if (amount <= acc.getBalance()) {
		            acc.setBalance(acc.getBalance() - amount);
		            notify.SendSMS(acc.getMobileno(),
		                    "₹" + amount + " debited. Balance ₹" + acc.getBalance());
		            notify.SendEmail(acc.getEmail(),
		                    "Withdrawal successful. Balance ₹" + acc.getBalance());
		        } 
			 else {
		            System.out.println(" Insufficient Balance!");
		        }
		    }
			
		
		public void CheckBalance(BankingApplication acc) 
		{
			System.out.println(" Current Balance: ₹" + acc.getBalance());
		}
	}


