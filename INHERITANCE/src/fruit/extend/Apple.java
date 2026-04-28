package fruit.extend;

import fruit.Fruit;//패키지 달라서 임포트해야됨. 
import fruit.Nutrition;

public class Apple extends Fruit {
	
	public Apple(){//생성자에다가 하드코딩 
		
		super("green");
		//생성자가 무조건 먼저 생성되어야 함. 
		}
	public Nutrition getNutrients() {
		return null; 
	}
}
