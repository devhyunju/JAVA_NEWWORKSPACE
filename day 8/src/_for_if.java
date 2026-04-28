
public class _for_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			if (1 == i % 2)  { // 홀수라면 더해라
				sum += i;	
			}

		}
		System.out.println(sum);
	}

}
