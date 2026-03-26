package CoreJavaTraning;

import java.util.ArrayList;

public class JavaStream1 {

	public void reqular() {
	ArrayList<String>  names =  new ArrayList<String>();
	names.add("Anthony");
	names.add("Ajay");
	names.add("Don");
	names.add("Ajith");
	names.add("David");
	int count = 0;
	
	
	for(int i=0; i<names.size(); i++) {
		
		String actual = names.get(i);
		if(actual.startsWith("A")) {
			
			count++;
			
			
		}
	}
	
	
	System.out.println(count);

}
}