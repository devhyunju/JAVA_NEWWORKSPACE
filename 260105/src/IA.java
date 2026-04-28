
public interface IA {
	public static final int A = 10;
	//인터페이스 변수는 이미 static final 
	void a();
	default void a2() {}
	static void a3() {}
	
}
