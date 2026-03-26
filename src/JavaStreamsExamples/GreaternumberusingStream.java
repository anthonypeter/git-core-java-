package JavaStreamsExamples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class GreaternumberusingStream {
	
	@Test
	public void Higernumber() {
		
		/*ArrayList<Integer> value = new ArrayList<Integer>();
		value.add(10);
		value.add(13);
		value.add(19);
		value.add(197);
		value.add(11);*/
		int[] a = {10, 45, 67, 23, 89, 90};
		
            //minimum number 
	         int SmallerValue = Arrays.stream(a).max().orElse(Integer.MIN_VALUE);
			 System.out.println("Smallest number: " + SmallerValue);
			 
		//Max number
			List<Integer> list1 = new ArrayList<>(Arrays.asList(10, 45, 67, 23, 89, 12));
	        int greaterValue = list1.stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE);
	        System.out.println("Greatest number: " + greaterValue);
	        //Arrays.stream(a).sorted().forEach(s->System.out.println(s));
		
		 //Sort the numbers
			//List<Integer> list = new ArrayList<>(Arrays.asList(10, 45, 67, 23, 89, 12));
			//list.stream().sorted().forEach(s->System.out.println(s));
		
		//Sort the numbers in descenthing order
				Arrays.asList(10,30,45,78,98,01).stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList())
				.forEach(s->System.out.println(s));
			
		 
		
		
		
       
		
	}

	
}
