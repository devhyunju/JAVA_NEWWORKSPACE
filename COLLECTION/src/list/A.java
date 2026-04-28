package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class A {
	List<Fruit> list = new ArrayList<Fruit>();
	List<Fruit> a(List<Fruit> list) {
/*		list.add(10);
		list.add("Hello");
		list.add(true);
		list.add(true);//중복 허용'
	
*/
		if(list.isEmpty()) list = new ArrayList<Fruit>); 
		Iterator<Fruit> ite =list.iterator(); 
		list.add(new Fruit());
		list.add(new Fruit());//중복 허용
		
		//꺼낼때
//		boolean b = (boolean) list.get(2);
		Fruit fruit = list.get(3); 
		list.remove(2);
		System.out.println();
		return list; 
		
	}
}
