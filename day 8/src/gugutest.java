import java.util.Scanner;

public class gugutest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int o = 0;
		int annser;
		double x = 0;
		long start = 0;
		long end = 0;
		double time = 0;

		Scanner sc = new Scanner(System.in);

		for (int i = 2; i <= 9; i++) {
			if (o == 1) {
				break;
			}
			for (int j = 2; j <= 9; j++) {
				
					start = System.currentTimeMillis();
					
					System.out.printf(" %d * %d = ?   ", i , j );
					annser = sc.nextInt();
					
					end = System.currentTimeMillis();

				if (i * j == annser) {
					time = (end - start);
					System.out.println("정답. (" + time / 1000.0 + ")초");
				} else {
					o = 1;
					break;
				}

			}
		}
		if ( o == 1) {
			System.out.println("오답. 프로그램을 종료합니다.");
		} else {
			System.out.println("모두 맞췄습니다.");
		}
	}

}
