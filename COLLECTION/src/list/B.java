package list;

import java.util.LinkedList;

public class B {
	LinkedList list = new LinkedList();
	void b() {
		list.add(10);
		list.add("Hello");
		list.add(true);
		list.add(true);//중복 허용
		list.add(new Fruit());
		list.add(new Fruit());//중복 허용
		
		//꺼낼때
		boolean b = (boolean) list.get(2);
		Fruit fruit = (Fruit)list.get(3); 
		list.remove(2);
		System.out.println();
	}
}
