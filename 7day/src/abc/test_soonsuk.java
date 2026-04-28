package abc;

public class test_soonsuk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int coffeeNumber = 0;
		int money = 1000000;
		int coffeePrice = 3500;
		int amount = 0;
		
		for( ; money >= coffeePrice ; ) {
			money -= coffeePrice;
			coffeeNumber++;
			if(coffeeNumber%10==0 && coffeeNumber>1 ) {
			System.out.printf("커피번호 %d - 서비스\n", coffeeNumber);
			continue;
		}
			amount += 3500;
			System.out.printf("커피번호 %d - 누적금액(%d)\n", coffeeNumber, amount);
	}

}
}