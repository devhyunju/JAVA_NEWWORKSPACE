package share.impl;

import share.Bluetooth;
import share.SamsungElec;

public class Galaxy {

	void share(Bluetooth bluetooth) {
		if(bluetooth instanceof SamsungElec) {
			bluetooth.connect();
		}

	}

}
