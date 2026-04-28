package abc;

public class coffee_mondai {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 0;

		for (int i = 3500; i < 1000000; i = i + 3500) {
			number = number + 1;
			System.out.printf("커피번호 %d 누적 금액 %d원\n", number, i);
			

			if (number % 11 == 0) {
				number = number + 1;
				System.out.printf("*서비스입니다.* 커피번호 %d 누적 금액 %d원\n", number+1, i);
				
			}
		}

	}
}