package CoreJavaTraning;

public class BasicProgram3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * 3
		 * 6 9
		 * 12 15 18
		 */
		int k=3;
		
		
		for(int i=0; i<3; i++) {
			
			
			for(int j=1; j<=i+1; j++) {
				
				System.out.print(k);
				System.out.print("\t");
				k=k+3;
				
				
			}
			
			System.out.println("");
		}

	}

}
