package CollectionsOnJava;

import java.util.HashSet;
import java.util.Iterator;

public class hassetexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> hs = new HashSet<String>();
		
		hs.add("USA");
		hs.add("UK");
		hs.add("India");
		hs.add("India");
		hs.add("pak");
		hs.add("rus");
		
		System.out.println(hs);
		
		//System.out.println(hs.remove("USA"));
		System.out.println(hs);
		System.out.println(hs.size());
	    System.out.println(hs.isEmpty());
	    
	   Iterator<String> i = hs.iterator();
	   System.out.println(i.next());
	   while(i.hasNext()) {
		   
		   
		   //System.out.println(i.next());
	   }
		

	}

}
