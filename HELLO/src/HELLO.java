import java.math.BigDecimal;
import java.security.AlgorithmConstraints;

public class HELLO {
	public static void main(String[] args) {
		
		// 실수 연산
		BigDecimal a1 = new BigDecimal("0.1");
		BigDecimal b2 = new BigDecimal("0.2");
		System.out.println(a1.add(b2));
	}
}