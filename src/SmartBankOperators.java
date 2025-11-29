
public class SmartBankOperators {
	public static int updatedBalance;

	public static void main(String[] args) {
		
		System.out.println("==============================================");
		System.out.println("Welcome to Smart Bank Operator Demo");
		System.out.println("==============================================");
		
		double balance = 5000;
		double deposit = 2000;
		double withdrawal = 1000;
		
		arithmeticOperators( balance,  deposit,  withdrawal);
		unaryOperators();
		assigmentOperators();
		relationalOperators(balance);
		logicalOperators();
		bitwiseOperators();
		ternaryOperator(balance);
		shiftOperators();
		instanceofOperators();
		miscellaneousOperators();
		
		System.out.println("\n=========================================");
		System.out.println("End of Smart Bank Operator Demonstration");
		System.out.println("===========================================");
	}
	static void arithmeticOperators(double balance, double deposit, double withdrawal) {
		System.out.println("\nArithmetic Operators Demo:");
		
		double updatedBalance = balance+deposit-withdrawal;
		double interest = (updatedBalance * 5)/100;
		double yearlyInterest = interest*12;
		double remainder = (int)yearlyInterest%7;
		
		System.out.println("Updated Balance:"+ updatedBalance);
		System.out.println("Monthly Interest:"+interest);
		System.out.println("Yearly Interest:"+yearlyInterest);
		System.out.println("Remainder(YearlyInterest%7):"+remainder);
	}
	
	static void unaryOperators() {
		System.out.println("\nUnary Operators Demo:");
		int transactions = 5;
		
		System.out.println("Initial Tranactions:"+transactions);
		
		++transactions;
		transactions++;
		transactions--;
		
		System.out.println("Final Transaction Count:"+transactions);
		
		boolean accountActive=false;
		System.out.println("!accountActive="+(!accountActive));
	}
		
	static void assigmentOperators() {
		System.out.println("\nAssignment Operator demo:");
		double cashback = 200;
		cashback+=50;
		cashback-=30;
		cashback*=2;
		cashback/=4;
		System.out.println("Final Cashback:"+cashback);
	}
	
	static void relationalOperators(double balance) {
		System.out.println("\nRelational Operators Demo:");
		double minBalance = 1000;
		System.out.println("Is balance>minBalance?"+(balance>minBalance));
		System.out.println("Is balance = minBalance?"+(balance==minBalance));
		System.out.println("Is balance != minBalance?"+(balance != minBalance));
	}
	static void logicalOperators() {
		System.out.println("\nLogical Oparetors Demo:");
		boolean hasKYC = true;
		boolean hasPAN = false;
		
		if(hasKYC && hasPAN)
			System.out.println("Account Fully Verified");
		else if(hasKYC||hasPAN)
			System.out.println("Partially Verified Account");
		else System.out.println("Verification Incomplete");
	}
	
	static void bitwiseOperators() {
			System.out.println("\nBitwise OperatorsDemo:");
			int a=5;
			int b=3;
			System.out.println("a&b = "+(a&b));
			System.out.println("a|b = "+(a|b));
			System.out.println("a^b ="+(a^b));
			System.out.println("~a = "+(~a));
			}
		static void ternaryOperator(double balance) {
			System.out.println("\nTernary Operator Demo:");
			String customerType = (balance>=5000)?"Gold Customer ":"Regular Customer";
			System.out.println("Customer Type:"+customerType);
			}
		
		static void shiftOperators() {
			System.out.println("\nShift Operators Demo:");
			int rewardPoints=8;
			System.out.println("rewardPoints<<1:"+(rewardPoints<<1));
			System.out.println("rewardPoints>>1:"+(rewardPoints>>1));
		}
		static void instanceofOperators(){
			System.out.println("\ninstanceof Operator Demo:");
			SmartBankOperators obj = new SmartBankOperators();
			System.out.println("obj instanceof SmartBankOperators?"+(obj instanceof SmartBankOperators));
		}
		static void miscellaneousOperators() {
			System.out.println("\nMisceellaneous Operator Demo:");
		String[] services = {"Deposit","Withdraw","Check Balance","Loan"};
			System.out.println("services[2]="+services[2]);
			
			SmartBankOperators sbo = new SmartBankOperators();
			System.out.println("Class name using Dot operator:"+sbo.getClass().getSimpleName());
			System.out.println("Calling method using():"+calculateEMI(40000,10,12));
		}
		
		static double calculateEMI(double principal, double rate, int months) {
			double interest = (principal*rate*months)/(100*12);
			
			return principal+interest;
			
		}
}	