import java.math.BigDecimal;

public class G {
	public static void main(String[] args) {
		
		BigDecimal price = new BigDecimal("19.99");
		BigDecimal quantity = new BigDecimal("3");
		BigDecimal taxrate = new BigDecimal("0.08");

		//계산 
		BigDecimal subtotal = price.multiply(quantity);
		BigDecimal tax = subtotal.multiply(taxrate);
		BigDecimal total = subtotal.add(tax);
		
		System.out.println(subtotal); //59.97
		System.out.println(tax); //4.7976
		System.out.println(total); //64.7676
		
		
		
	}
}
