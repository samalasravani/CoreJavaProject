

public class Bank {
	void showWelcomeMessage() {
		System.out.println("Welcome to State Bank Of India 🏦");
	}
    void showTodayBankTimings() {
    	System.out.println("Bank Timings: ⏰10 AM To 5 PM ");
    }
    void showHelpCenter() {
    	System.out.println("📞Need help? Vsit Bank Help Center.");
    }
   void openAnAccount(String personName, long accountNo) {
	   System.out.println("Person Name:" +personName +" "+ "Account No:"+accountNo);
   }
   void removeAccount(long accountNo) {
	   System.out.println("Remove A/C NO:"+ accountNo);
   }
   void activeAccount(String personName, long number) {
	   System.out.println("Active Account Name:"+personName+" "+"Account NO:"+number);
   }
   String accountHolderName() {
	   return "Sravani";
   }
   String address() {
	   return "Khammam";
   }
   double accountBalance() {
	   return 25425.65;
   }
   double calculateLoanAmount(double loanAmount, int months, int interestRate) {
	 double total = (loanAmount/100)*12;
	 return total;
   }
   double creditCardBill(String personName) {
	   return 25000;
   }
   int loanInterestRateForDay(int interestRate) {
	   if(interestRate<=30)return 2;
	   else if(interestRate<=60)return 4;
	   else return 5;
   }
   
	public static void main(String[] args) {
		Bank B = new Bank();
		B.showWelcomeMessage();
		B.showTodayBankTimings();
		B.showHelpCenter();
        B.openAnAccount("Sravani", 2514524562552L);
        B.removeAccount(2514524562552L);
        B.activeAccount("Sravani", 2514524562552L);
        System.out.println("Account Holder Name:" + B.accountHolderName());
        System.out.println("Address:"+B.address());
        System.out.println("Account Balance:"+B.accountBalance());
        System.out.println("Loan Amount:"+B.calculateLoanAmount(50000, 12, 2));
        System.out.println("Credit Card Bill:"+B.creditCardBill("Sravani"));
        System.out.println("Interest Rate:"+B.loanInterestRateForDay(40));
	}

}
