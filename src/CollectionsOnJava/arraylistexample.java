package CollectionsOnJava;

import java.util.ArrayList;
import java.util.Iterator;


public class arraylistexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList<String> a = new ArrayList<String>();
	    a.add("anthony");
	    a.add("peter");
	    System.out.println(a);
	    a.add(0, "Lawrence");
	    System.out.println(a);
	    a.remove(1);
	    System.out.println(a.indexOf("peter"));
	    System.out.println(a.contains("peter"));
	    System.out.println(a.isEmpty());
	    System.out.println(a.size());
	    
	    
	    Iterator<String> i = a.iterator();
	    
	    while(i.hasNext()) {
	    System.out.println(i.next());

	}

}
}
