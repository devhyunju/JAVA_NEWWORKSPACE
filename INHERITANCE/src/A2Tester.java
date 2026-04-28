
public class A2Tester {

	public static void main(String[] args) {
		A2 a2 = new A2(); 
		a2.a();
		A a = a2; //A2타입을 A로 바꿔버림
		a.a();
		
		
		
		a2.a2();
		
		
		System.out.println(a.a);
	}

}
