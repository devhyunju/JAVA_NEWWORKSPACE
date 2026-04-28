
public class CoffeeShopTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// - 주문이 안되도록 만든다.
		
		CoffeeShop coffeeShop = new CoffeeShop();
		for (int i =1 ; i <= 200; i ++) {
			coffeeShop.order();
			
		}
		coffeeShop.showMaxCup();
	}

}
