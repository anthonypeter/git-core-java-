package LogicalPrograms;

import java.util.Arrays;

public class EvenOrOddNumbers {

	public static void main(String[] args) {
		
		
		int [] numbers = {10,23,43,20,60,68,90};
		
		
		//Arrays.stream(numbers).filter(n-> n % 2 == 0).forEach(System.out::println);
		
		
		
		for(int num :numbers) {
			
			if(num % 2 == 0) {
				
				System.out.println("even number" +num);
				
			}else {
			System.out.println("odd number" +num);
		}
		}
		
		
	}
	
		
	
}

		
		
		

	
