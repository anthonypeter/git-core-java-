package ArrayExamples;

public class SortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		/*int a = 1;
		int b = 3;
		//swap the value by a value as b and b value as a
		
		//initatite a new varibale 
		
		/*int temp = 0;
		
		temp = a;
		a = b;
		b = temp;
		
		
		System.out.println(a);
		System.out.println(b);*/
		
		//sort the number not using  new variables
		
		/*a = a+b; //4
		b = a-b; //1
		a = a-b; //3
			
		System.out.println(a);
		System.out.println(b); */
		   int a[]= {11,6,1,4,9};
		   int temp;
		   
		   for(int i=0; i<5; i++) {
			   
			   for(int j=i+1; j<5; j++) {
				   
				   if(a[i]>a[j]) {
					   
					   temp = a[i];
					   a[i] = a[j];
					   a[j] = temp;
					   
				   } 
			   }
			       
		   }
		   for(int i=0; i<5; i++) {
			   
			   System.out.println(a[i]);
			   
		   }
		   
	}
	

}
