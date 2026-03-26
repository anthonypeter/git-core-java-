package JavaStreamsExamples;

import java.util.stream.Collectors;
import java.util.stream.IntStream;


import org.testng.annotations.Test;
@Test
public class ReverseStringUsingStream {
	
	public void reverseString() {
		
		String name = "Anthony";

        String reversed = IntStream.range(0, name.length())
                .mapToObj(i -> name.charAt(name.length() - 1 - i))
                .map(ch -> String.valueOf(ch))
                .collect(Collectors.joining());
        

        System.out.println("Reversed Name: " + reversed);
        
        
        
			
		}
		
		
		

		
	}
	
	


