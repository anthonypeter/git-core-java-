package JavaStreamsExamples;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class Javastream2 {
	
	public void streamsMap() {
		ArrayList<String>  names =  new ArrayList<String>();
		names.add("Anto");
		names.add("Ajay");
		names.add("Don");
		names.add("Ajith");
		names.add("David");
		
		//print the name with the last letter 'a' convert into uppercase
		
		Stream.of("anthony", "peter", "Lawreance", "jenifer", "aknas" ).filter(s->s.endsWith("r")).map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
		
		//print the name with the start letter 'a' in upper case in sorted order
		List<String> names1  = Arrays.asList("anthony", "peter", "Lawreance", "jenifer", "aknas" );//covert arrays into list
		names1.stream().filter(s->s.startsWith("a")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//merging with tow differnt streams
		
		Stream<String> newstream = Stream.concat(names.stream(), names1.stream());
		//newstream.sorted().forEach(s->System.out.println(s));
		boolean flag = newstream.anyMatch(s->s.equalsIgnoreCase("don"));
		System.out.println(flag);
		Assert.assertTrue(flag);
	}
	
	

}
