
public class _odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i = 0;
		while (i <= 10) {

			if (i % 2 == 1) { // 홀수라면
				i++; // 먼저 i를 증가시키고
				continue; // 아래 출력은 건너뜀
			}

			System.out.println(i); // 짝수만 출력됨
			i++;
		}

	}
}