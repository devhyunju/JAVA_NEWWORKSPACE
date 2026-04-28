
public class _bClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		_bRealClass Class = new _bRealClass();
		
		Class.B(12);
		Class.c = 110;
		System.out.println(Class.c);
		
		A Class2 = new A();
		
		System.out.println(Class2.c);
		
		
		System.out.println("c클래스");
		
		Class2.Ya();
		
		new B(); // B클래스를 생성한다. B클래스가 메모리에 올라간다.
		// 메모리에 올라가기만 하고, 참조 변수가 없다.
		
		C c = new C(20);
		System.out.println(c.c);
		c.c(10);
		System.out.println(c.c);
		
		c.c(10,20);
		System.out.println(c.c);
		
	}

}
