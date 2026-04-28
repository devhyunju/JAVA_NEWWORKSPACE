package abc;

public class test2_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int won = 3500;
		int point = 0;

		for (int i = 1; won <= 1000000; i++) {
			System.out.printf("커피번호 %d - 누적금액(%d원)\n", i, won);
			point += 1;

			if (point == 10) {
				i += 1;
				System.out.printf("*서비스*커피번호 %d - 누적금액(%d원)\n", i, won);
				point = 0;
			}
			won += 3500;
		}
	}
}