package divisha;

public class BankingApplication {

		private String holdername;
		private int accountno;
		private String password;
		private int pin;
		private double balance;
		
		private String aadharNo;
		private String panno;
		private String mobileno;
		private String email;
		private boolean kycverification;
		
		
		
		public BankingApplication() {}
		
		public BankingApplication(String holder_name,int account_no,String pass_word,int pin_no,double balance,
								String aadhar_No,String pan_no,String mobile_no,String email_id,boolean kyc_verify) 
		{
			this.holdername=holder_name;
			this.accountno=account_no;
			this.password=pass_word;
			this.pin=pin_no;
			this.balance=balance;
			this.aadharNo=aadhar_No;
			this.panno=pan_no;
			this.mobileno=mobile_no;
			this.email=email_id;
			this.kycverification=kyc_verify;
			
		}

		public String getHoldername() {
			return holdername;
		}

		public void setHoldername(String holdername) {
			this.holdername = holdername;
		}

		public int getAccountno() {
			return accountno;
		}

		public void setAccountno(int accountno) {
			this.accountno = accountno;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public int getPin() {
			return pin;
		}

		public void setPin(int pin) {
			this.pin = pin;
		}

		public double getBalance() {
			return balance;
		}

		public void setBalance(double balance) {
			this.balance = balance;
		}

		public String getAadharNo() {
			return aadharNo;
		}

		public void setAadharNo(String aadharNo) {
			this.aadharNo = aadharNo;
		}

		public String getPanno() {
			return panno;
		}

		public void setPanno(String panno) {
			this.panno = panno;
		}

		public String getMobileno() {
			return mobileno;
		}

		public void setMobileno(String mobileno) {
			this.mobileno = mobileno;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public boolean isKycverification() {
			return kycverification;
		}

		public void setKycverification(boolean kycverification) {
			this.kycverification = kycverification;
		}	
			
	}

