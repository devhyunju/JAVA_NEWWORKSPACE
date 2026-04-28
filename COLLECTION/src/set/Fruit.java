package set;

import java.util.Objects;
import java.util.Objects;

public  {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             xy
	String name;
	public String()
	public Fruit(String Name) {
		this.name = name; 
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(this.name);
	}
	
	@Override
	public boolean equals(Object obj) {
		return this.name == ((Fruit)obj).name; 
		
	}
}
