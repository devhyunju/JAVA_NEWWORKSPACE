package intermediate;

public class A {
	//구구단을 출력하시오 
	
	void a() {
		for(int i = 2; i <=9 ; i++) {
			for(int j = 1; i <= 9 ; j++) {
				System.out.printf("%d * %d = %d", i, j, i*j );
			}
		}
	}
}
