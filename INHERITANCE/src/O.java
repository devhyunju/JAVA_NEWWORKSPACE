
public class O {
	N n = new N(); // 생성자는 new 할때만 사용됨
	
	void o() {
		n.n = 10; //메소드 안에서 사용해야함. 
		N.N = 10; //static 부를때는 클래스명 점찍고 부르면 됨
		n.n();
		N.n2();
	}
	
	
}
