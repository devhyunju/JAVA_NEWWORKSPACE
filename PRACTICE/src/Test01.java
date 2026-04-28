
public class Test01 {

	public static void main(String[] args) {
		int i = 1; 
		int sum = 0; 
		for( ; i <10; i++) {
			if( 1 == i%2 ) {
				continue; 
			}
			if(10 < sum) {
				break;
			}
			sum += i; 
		}		
	System.out.printf("%d : %d = ", i, sum);
	}
	
}
