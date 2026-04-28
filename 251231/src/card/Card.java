package card;

public class Card {
	/**
	 * 
	Point point; 
	ShoppingMall shoppingmall; 
	
	void shoppingpoint(Point point) {
		shoppingmall.buy();
		this.point = point; 
		
	}
	 */
	Point[] pointArr; 
	int idx; 
	
	void use() {
		pointArr[idx] = new Point();
		idx++;
		
	}
}
