package ArrayExamples;

public class GreaterNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * 2 4 5  (00 01 02)
		 * 3 4 7  (11 12 23)
		 * 1 2 9  (21 22 23)
		 */
		
		int abc[] [] = {{2,4,15},{3,4,0},{1,2,9}};
		int max = abc[0][0];
		
		for(int i=0; i<3; i++) {  //column loop
			
			for(int j=0; j<3; j++) {  ///Row loop
				
				if(abc[i] [j]>max) {
					
					max = abc[i][j];
					
					//System.out.println(min);	
					
				}
				
			}
			
		}
		
		System.out.println(max);
		
		
	
		
	}


	}


