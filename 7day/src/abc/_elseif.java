package abc;

public class _elseif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int score = 90;
		int score2 = 90;
		if ( 90 <= score ) {
			System.out.println("A");
			
		} else if ( 80 <= score2 ) { // 논리적 오류
			System.out.println("B");
			
		} else if (70 <= score ) {
			System.out.println("C");
			
		} else {
			System.out.println("D");
			
		}
	}

}
