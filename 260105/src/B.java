
public class B {
	int b; 

	void b() {
		A a = new A(); 
		a.a = 10; //참조변수에 넣어줘야 그 다음에도 활용 가능. 
		a.a();
		
		A.A = 10; 
		A.a2(); //스태틱 변수들은 클래스 이름 쓰고 쓰면 됨. 
		
		
		
		
		
		
		
	}
}
