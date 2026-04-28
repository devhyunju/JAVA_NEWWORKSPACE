package advanced.ext;
/**
 * Inheritance, extends, super, final, Overriding, abstract, interface, implements
 */
public class C extends D{
	int d; 
	

	
	void c() {
		this.d = 10; 
		super.d = 20;
		super.d();
	// 점을 찍을 필요 없음. 하나의 소스라고 생각. 
		
		
	}
	void d() {
		this.d = 10; 
		super.d = 20;
		System.out.println(d);
	}//오버 라이딩 
}
