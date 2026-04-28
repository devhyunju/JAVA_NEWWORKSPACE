package abc;

public class test_continue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		
		
		for (int i = 1 ; i <= 100; i++) {
			if( 0 == i % 3 && 0 == i % 5 ) {
				sum += i;
				continue;
				
			}
			if ( 0 == i % 5 ) {
				sum += i;
				continue;
				
			}
			
		}
		System.out.println(sum);
	}
	

}
