package ArrayExamples;

public class ArrayBasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = new int[6];
		
		/*values of an array*/
		
		a[0]=1;
		a[1]=3;
		a[2]=0;
		a[3]=2;
		a[4]=9;
		a[5]=5;
		
		System.out.println(a[1]);
		
		int b[] = {1,3,0,2,9,5};  /*stright way you declering an array*/
		
		
		for(int i=0; i<b.length; i++) {
			
			System.out.println(b[i]);
			
			
			
		}
		
	}

}
