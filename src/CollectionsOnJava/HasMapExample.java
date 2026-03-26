package CollectionsOnJava;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;




public class HasMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String > hm = new HashMap<Integer,String>();
		 hm.put(0, "Anthony");
		 hm.put(1, "Peter");
		 hm.put(3, "Lawrence");
		 System.out.println(hm);
		 hm.remove(0);
		 System.out.println(hm);
		 
		 Set sn = hm.entrySet();
		 Iterator it = sn.iterator();

		 while(it.hasNext())
		 {
		     Map.Entry mp = (Map.Entry) it.next();
		     System.out.println(mp.getKey());
		     System.out.println(mp.getValue());
		 }

		 
		 

	}

}

