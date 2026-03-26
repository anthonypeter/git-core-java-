package ArrayExamples;

public class MultidimentionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int a[] [] = new int[2] [3];
		
		/*values of an array*/
		
		a[0] [0]=1;
		a[0] [1]=3;
		a[0] [2]=0;
		a[1] [0]=2;
		a[1] [1]=9;
		a[1] [2]=5;
		
		//int b[] = {1,3,0,2,9,5}; 
		
		for(int i=0; i<2; i++) {     //row
			
			for(int j=0; j<3; j++) {   //column
				
				System.out.println(a[i] [j]); 
				
				
			}
			
			
		}
		

	}

}
