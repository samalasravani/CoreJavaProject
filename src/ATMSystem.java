

public class ATMSystem {

	public static void main(String[] args) {
		double balance = 5000;
		String pin = "1234";
		int option = 3;
		
		if(pin.equals("1234")) {
			System.out.println("PIN VERIFIED");
			
			if(balance>0) {
				switch(option) {
				case 1:
					System.out.println("Deposit Selacted");
					break;
				case 2:
					System.out.println("Withdraw Selacted");
					if(balance>=1000)
					System.out.println("Withdrawel Successful");
					else
						System.out.println("Insufficient Balance");
					break;
				case 3:
					System.out.println("Check Balance₹"+balance);
					break;
					default:
				System.out.println("Invalid option");
						
				}
			}else{
			System.out.println("Account Balance is Zero");	
			}
		}else {
			System.out.println("Invalid PIN");
		}

	}

}
