package fruit;

import fruit.extend.Apple;

public class FruitMarket {
	Fruit[] fruits; 
	
	void buy(Fruit fruit) {
		fruits[0] = fruit;
	}
	
	Fruit sell(String name) {
		if ("Apple".equals(name)) {
			return new Apple();
		}
		return null;
			
	}
}
