
public class ETester {

	public static void main(String[] args) {
		C c = new D(); //추상클래스는 미완성이라 new 불가 
		E e = (E)c;
		
		System.out.println(e.c);
		
		
	}

}
