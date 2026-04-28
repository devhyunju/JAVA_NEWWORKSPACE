package abc;

public class test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		// 실습 1 커피 한잔당 가격은 3500원이다. 손님이 백만원으로 커피를 주문하는 상황을 아래와 같이 출력하시오
		// 예) 커피번호 2 - 누적금액 7000원
		int n = 0;
		for (int i = 1;; i++) {
			n += 3500;
			if (i % 11 == 0) {
				n -= 3500;
				System.out.printf("커피번호 %d - *서비스* 누적금액 (%d원)\n", i, n);
			}

			else if (n < 1000000) {

				System.out.printf("커피번호 %d - 누적금액 (%d원)\n", i, n);
			} else {
				break;

			}
		}

	}
}
