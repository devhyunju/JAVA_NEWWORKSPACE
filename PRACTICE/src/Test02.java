
public class Test02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b = new B();
		A a = new B(); 
		a.a += a.a(5) + b.a(5);
		
		System.out.printf("%d", a.a);
	}

}
