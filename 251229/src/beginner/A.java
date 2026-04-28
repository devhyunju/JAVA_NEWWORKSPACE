package beginner;
/**
 * 초급 
 * - if, for, while, break, continue,
 */

public class A {

	//10부터 1까지 출력하시오. 거꾸로 연산 
	void a3() {
		for(int i = 10; i >= 1; i--)
		System.out.println(i);
	}
		
	
	//1~10까지 짝수의 합을 구하시오. 
	int j; 
	int sum2; 
	void a2() {
		int i = 1; 
		int sum = 0; 
		while(true) {
			if(1 == i %2 ) {
				i++; 
				continue; 
			}
			
			sum += i; 
			System.out.println(i);
			i++; 
			if( 11 <= i) {
				break; 
			
			}
			
			
		}
	
		System.out.println(sum);
	}
	
	
	void a() {
		int sum = 0; 
		for(int i = 1; i <= 10; i++) {
			//순서: 초기식->조건식->코딩->증감식->조건식
			
			if(1 == i %2 ) {
				continue; 
				
				
			} 
			sum +=i; 
			System.out.println(i);
		
			
		}
	}
}
