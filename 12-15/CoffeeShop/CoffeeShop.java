
public class CoffeeShop {
	int MAX_CUP = 100;
	
	void order() {
		--MAX_CUP;
	}
	
	void showMaxCup () {
		System.out.println(MAX_CUP);
	}
}
