package JavaStreamsExamples;

import java.util.ArrayList;
import java.util.stream.Stream;

import org.testng.annotations.Test;
@Test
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
	long count1 = names.stream().filter(s->s.startsWith("A")).count();
	System.out.println(count1);
	
	//using stream off method print the result
	long count2 = Stream.of("anthony","ajay","akash","ajith","david").filter(s->s.startsWith("a")).count();
	System.out.println(count2);
	
	//print all the elements
	names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
	
	//print limit values
	names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));

}
	
}