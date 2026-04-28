
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b1 = new B();
		B b2 = new B();
		b2 = b1;
		new C().c(b2, 10);
		System.err.println();
	}

}
