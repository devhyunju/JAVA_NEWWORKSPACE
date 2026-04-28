package advanced;

public class Tester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new A(10); 
		A a2 = new A(20);
		System.out.println(a.a);
		System.out.println(a2.a);
		A.A = 10; 
		A.a3();
		
	}

}
