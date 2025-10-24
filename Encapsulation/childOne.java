package Encapsulation;

import java.util.*;
import java.util.Map.Entry;

public class childOne {
	
	public static void main(String[] args) {
		
		//Set <Parent> c= new HashSet<>();
		 Map<Integer,Parent> map=new HashMap<>();
		Parent a=new Parent();
		a.setId(123);
		a.setName("Aakash");
		a.setMblno(8870165602l);
		
		Parent b=new Parent();
		b.setId(456);
		b.setMblno(8870165623l);
		b .setName("Ajai");
		
		 map.put(a.getId(), a);
		 map.put(b.getId(), b); 
	
		
		for(Entry<Integer,Parent>entry:map.entrySet()) {
	         Integer key=entry.getKey();
			System.out.println(key);
			
			Parent Value= entry.getValue();
			System.out.println(Value.getName() + " " +  Value.getMblno());
		    
		   
		
//		c.add(b);
//		c.add(a);
//		for(Parent x:c) {
//		System.out.println(x.getId());
//		System.out.println(x.getMblno()); 
//		System.out.println(x.getName());
	}
	}
}
