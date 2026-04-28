
public class Test {
	
	//전역변수
	int global;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//매소드변수 지역변수
		int x = 10;
		int y = 20;
		int o = x;
		
		x = y;
		y = o;
		
		System.out.printf("x: %d, y: %d, temp: %d", x, y, o);
	}
	
	// 변수의 명명규칙

}
