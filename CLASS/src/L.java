
public class L {
	//인스턴스 변수 
	private static L l = new L(); 
	
	//클래스 변수
	static int L; //정적인 변수 
	//디폴트 생성자
	L(){}
	
	//인스턴스 메소드 
	static L l() {
		return l; 
	}
	
}
