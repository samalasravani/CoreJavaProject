

public class Amazon {

	//Method 1: Display welcome message
	void showWelcomeMessage() {
		System.out.println("Well come to Amazon🛒");
	}
	
	
	//Method 2: Show today deals
	void showTodayDeals() {
		System.out.println("🔥 Today's Deals: Up to 50% off");
	}
	
	
	//method 3: Show help center info
	void showHelpCenter() {
		System.out.println("📞Need help? Visit Amazon Help Center.");
		
	}
	
	//2.Methods with parameters without return 
	
	//method 1 :Add item to cart
	void addIteamToCart(String itemName, int quantity) {
		System.out.println(quantity +"x"+itemName+"add to your cart");
	}
	
	//Method 2 Remove item from cart
	void removeItemFromCart(String itemName) {
		System.out.println("itemName+remove frome your cart ❌");
	}
	
	//Method 3 Update item quantity
	void updateItemQuantity(String itemName, int newQty) {
		System.out.println("Updated"+itemName+"quantity to"+newQty);
		
	}
	
	
	//3.Method without parameter with return
	
	//Method 1: Get logged-in username
	String getUserName() {
		return "Ashok123";
	}
		
	//Method 2: Get user's delivery city
	String getDeliveryLocation() {
		return "Hyderabad" ;
	}
		
	//Method 3: Get avau=ilable Amazon pay balance	
		double getWalletBalance() {
			return 1552.5;
		}
	
//Method with parameter with retuen
		//Method 1: Calculate total price after discount
		double calculateTotal(double price, int quantity, double discountPrice ) {
			double total =price*quantity;
			double discount = (discountPrice/100)*total;
			return total-discount;
			
		}
		
		
		
		//method 2: Calculate delivary chargebased on city
		double getDelivaryCharge(String city) {
			if(city.equalsIgnoreCase("Hyderabad"))return 40.0;
			else if (city.equalsIgnoreCase("Mumbai"))return 60.0;
			else return 80.0;
		}
	
		
		//Method 3: Calculate estimated delivery days based on distence
		int estimatedDeliveryDays(int distanceKm) {
			if(distanceKm <=50) return 1;
			else if(distanceKm <=200) return 3;
			else return 5;
		}
	
	public static void main(String[] args) {
		Amazon A =new Amazon();

		
		A.showWelcomeMessage();
		A.showTodayDeals();
		A.showHelpCenter();
		A.addIteamToCart("Dress", 25);
		A.removeItemFromCart("Dress");
		A.updateItemQuantity("Dress",1);
		System.out.println(A.calculateTotal(50000, 5, 25));
		System.out.println(A.getDelivaryCharge("Mumbai"));
		System.out.println(A.estimatedDeliveryDays(5));
		System.out.println(A.calculateTotal(50000, 2, 15));
		System.out.println();
	

	}

}
