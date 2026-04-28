package abc;

public class odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		for (int i=1; i<=100; i++) {
			if ( 0 == i % 2 ) {
				sum += i;
			}
		}
		System.out.println(sum);
	}
	
}
