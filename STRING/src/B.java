
public class B {
	void b() {
	StringBuilder sb = new StringBuilder();//싱글스레드 
	sb.append("Hello");
	for (int i = 1; i <= 100 ; i++ ) {
		sb.append(i);
	}
	System.out.println(sb.toString());
	}
	
	void b2() {
		StringBuffer sb = new StringBuffer();//멀티스레드 
		sb.append("Hello");
		for (int i = 1; i <= 100 ; i++ ) {
			sb.append(i);
		}
		System.out.println(sb.toString());
		}
}	


