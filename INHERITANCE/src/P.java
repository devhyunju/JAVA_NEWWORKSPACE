
public class P {
	private static class P_INNER{//클래스로 클래스 변수 한번 더 감싸기
	private static P INSTANCE = new P();//스태틱이니까 대문자로 해야됨.
	}
	private P() {}
	
	public static synchronized P getInstance() { 
		//동시에 호출할때 충돌 안생기게 synchronized 해줘야 함.
		//멀티스레드에서 데이터 일관성을 위해.   
		return P_INNER.INSTANCE;
	}
	
	
}
