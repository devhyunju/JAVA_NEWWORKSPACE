package elec;

public interface Bluetooth {
	//상수 
	int version = 5; 
	//추상 메소드 
	void connectBluetooth();
	//default 메소드
	default void connectBluetoothModify() {}//파급력 큰 것 줄이기 위해 
	//static 메소드 
	static void b2() {}
	
}
