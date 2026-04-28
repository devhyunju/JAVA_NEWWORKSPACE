package fruit;

import fruit.extend.Apple;

public class FruitTester {

	public static void main(String[] args) {
		
		//다형성 
		Fruit fruit = new Apple();//애플을 과일이라고 하는 것. 
		if (fruit instanceof Apple) {
			Apple apple = (Apple)fruit;
			
		}
		Apple apple = (Apple)fruit; 
	}
	
}

