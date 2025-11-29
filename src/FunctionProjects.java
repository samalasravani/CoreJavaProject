
import java.time.LocalTime;
import java.util.Random;
public class FunctionProjects {
	//With Paramerers & With Return Type
	
	//Program 1: Calculate Area of a Rectangle
	
	static double findArea(double length, double width) {
		return length*width;
	}
	
	//program 2: Calculte final Salary With Bonus
	
	static double calculateSalary(double base, double bonusPercent) {
		double bonus = (base*bonusPercent)/100;
		return base + bonus;
	}
	
    //program 3: Chack if a Number is Prime
	
	static boolean isPrime(int num) {
		if(num<=1)return false;
		for(int i=2;i<=num/2;i++) {
			if(num%i==0)
				return false;
		}
		return true;
	}
	
	//With Parameters & Without Return Type
	
	//Program 4: Print Student Report
	
	static void displyReport(String name, int marks) {
		System.out.println("Student:"+name);
		System.out.println("Marks:"+marks);
		if(marks>=50)
			System.out.println("Result: Pass");
		else
			System.out.println("Result: Fail");
		System.out.println(".......................");
	}
	
	//Program 5: Deposit Money in Account
	
	static void deposit(String accHolder, double amount) {
		System.out.println("Depositing:" + amount + "into"+ " " + accHolder+ " " + "s amount....");
		System.out.println("Transaction Successful!");
	}
	
	//Program 6: Check if String is Palindrome
	
	static void checkPalindrome(String text) {
		String reversed = new StringBuilder(text).reverse().toString();
		if(text.equalsIgnoreCase(reversed))
			System.out.println(text + " " + "is a Palindrome");
		else 
			System.out.println(text + " " + "is Not a Palindrome");
	}
	
	//Without Parameters & Without Return Type
	
	//Program 7: Show Current Time
	
	static void currentTime() {
		System.out.println("⏰ Current Time:" + LocalTime.now());
	}
	
	//Program 8: Welcome Message
	
	static void showWelcome() {
		System.out.println("💐 Welcome to RealCode Synapse Java Training 💐");
		System.out.println("Let's master programming together!");
	}
	
	//Without Parameters & with Return
	
	//program 9: Generate Random OTP
	
	static int generateOTP() {
		Random r = new Random();
		return  100000+r.nextInt(900000);
	}
	
	//program 10: Get current Dollar to INR Rate
	
	static double getUsdToInrRate() {
		return 83.27;  //assume APIrate
	}
	
	//Program 11: Find Factorial
	
	static int findFactorial(int n) {
		int fact = 1;
		for(int i=1; i<=n; i++)
			fact*=i;
		return fact;
	}
	
	
	
	
	public static void main(String[] args) {
		double result = findArea(5.5,3.2);
		System.out.println("Area of Rectangle:"+result+"sq.units");
	double salary = calculateSalary(50000, 15);
	System.out.println("Total Slary(with bonus):" + salary);
	int number = 17;
	System.out.println(number + (isPrime(number)?" is Prime":"is Not Prime"));
    displyReport("Ashok",75);
    displyReport("Varnika",23);
    deposit("Monika",20000);
    deposit("Bhaskar",35000);
    checkPalindrome("madam");
    checkPalindrome("hello");
    currentTime();
    showWelcome();
    int otp = generateOTP();
    System.out.println("Your OTP is:"+otp);
    double rate = getUsdToInrRate();
    System.out.println("1 USD = " + rate);
    int num = 5;
    int result1 = findFactorial(num);
    System.out.println("Factorial of " + num + "=" + result1);
    
    
  //Generate Random Integer (Any Range)
    
    Random rand = new Random();
    for(int i=1;i<=3;i++) {
    float value = rand.nextFloat();  //between 0.0 and 1.0
    System.out.println("Random Float"+i+":"+value);
    }
    
    
  //Random 6-digit OTP Generator
    
    Random rand1 = new Random();
    int otp1 = 100000+rand1.nextInt(900000);  //ensures 6 digits
    System.out.println("Your OTP is:" + otp1);
	}

}
