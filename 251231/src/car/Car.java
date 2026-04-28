package car;

public class Car {
	Obstacle obstacle; 
	
	void moveBack() {
		while(true) {
			if(null != obstacle) {
				breakAuto();
				break;
			}
		}
	}
	void breakAuto() {
		
	}
}
