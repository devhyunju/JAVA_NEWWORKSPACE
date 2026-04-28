package advanced;
/**
 * 고급 
 * -class, constructor, this, method, new, instance, overloading, static
 */

public class A {
	int a; //인스턴스 변수
	static int A; //클래스 변수 
	{} // 인스턴스 초기화 블럭
	static {} // 클래스 초기화 블럭
	
	A(){} //기본 생성자
	
	A(int a){
		this.a = a;
		} //생성자 오버로딩 
	
	void a() {} // 인스턴스 메소드 
	
	void a(int a) {} // 인스턴스 메소드 오버로딩
	
	static void a3() {}  //클래스 메소드 
	
	
}
