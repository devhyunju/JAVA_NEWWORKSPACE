package fruit.extend;

import fruit.Fruit;
import fruit.Nutrition;

public class Orange extends Fruit {

	public Orange() {
		super("orange");	
	}
	protected Nutrition getNutrients() {//메소드 헤더
		return new Nutrition();
	}	
}
