import java.util.Scanner;

public class CoffeeShopTester {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// - 주문이 안되도록 만든다.
		
		int a = 100;
		
		CoffeeShop coffeeShop = new CoffeeShop(a);
		
		while ( true ) 
			{
			if(coffeeShop.MAX_CUP > 0) {
				Thread.sleep(1000);
				System.out.printf("커피 나왔습니다. 남은잔 %d \n",coffeeShop.MAX_CUP);
				coffeeShop.order();
				
					} else {
						
						System.out.println("sold out");
					break;
				}
			
			}
		
		coffeeShop.showMaxCup();
	}

}

