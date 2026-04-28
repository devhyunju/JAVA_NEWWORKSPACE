public class CoffeeShop {
	
	int MAX_CUP;
	final int PRICE_PER_CUP = 3500; // 상수
	int totalMoney; // 오늘 매출
	
	
	public CoffeeShop(int a) { // 컨트롤 스페이스 하면 나온다.
		// TODO Auto-generated constructor stub
		MAX_CUP = a;
	}
	
	void order() {
		if (MAX_CUP == 0) {
			return;
		} 
		else {
		--MAX_CUP;
		}
	}
	
	void showMaxCup () {
		System.out.println(MAX_CUP);
	}
}
