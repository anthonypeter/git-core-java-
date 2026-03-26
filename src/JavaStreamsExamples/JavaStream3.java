package JavaStreamsExamples;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;
@Test
public class JavaStream3 {
	public void JavaStreamCOllect() {
		
		
		List<String> ls = Stream.of("anthony", "peter", "Lawreance", "jenifer", "aknas" ).filter(s->s.endsWith("r")).map(s->s.toUpperCase())
		.collect(Collectors.toList());
		System.out.println(ls.get(1));
		
		  List<Integer> value = Arrays.asList(3,3,4,4,5,5);
		 // value.stream().distinct().forEach(s->System.out.println(s));
		  List<Integer> li= value.stream().distinct().sorted().collect(Collectors.toList());
		  System.out.println(li.get(2));
		  
		
	}

}
