package CoreJavaTraning;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "anthony";
		
		String t = "";
		
		
		for(int i=a.length()-1; i>=0; i--) {
			
			t = t+ (a.charAt(i));
			
			//System.out.println(t);
		}
		   System.out.println(t);
	
			
		      if(a.equals(t)) {
					System.out.println("its a palindorm");
					
				}
					
		       else {
					System.out.println("its  not a palindorm");
					
				
				
			}
		}
}
		
		
		
		

	



