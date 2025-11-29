
public class BankApp {


	int accountNumber;
	double balance;
	
	void disply() {
	System.out.println("A/C No:" + accountNumber+" | Balance:"+balance);
	}
	void deposit(double amount) {
		balance+=amount;
		System.out.println("Deposited:" + amount);
		System.out.println("New Balance:" + balance);
	}

	public static void main(String[] args) {
		BankApp P1 = new  BankApp();
		 P1. accountNumber = 528554;
         P1.balance = 50000;
         
         BankApp P2 = new BankApp();
         P2.accountNumber = 25585569;
         P2.balance = 100000;
         
//         
//       P1.deposit(20000);
//         P2.deposit(10000);
         
        System.out.println();
        System.out.println("Account Details");
        P1.disply();
        P2.disply();
        
         
         
         
	}


}
