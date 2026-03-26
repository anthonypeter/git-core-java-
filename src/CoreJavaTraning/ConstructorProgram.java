package CoreJavaTraning;

public class ConstructorProgram {
	
	
	public ConstructorProgram() {
		
		System.out.println("I am in constructor Class");
		
	}
	
    public ConstructorProgram( int a, int b) {
    	
    	
    	int c=a+b;
		
		System.out.println(c);
		
	}
	public ConstructorProgram(int a) {
		
		System.out.println("I am in third  constructor Class");
		
	}
	
	public void getData() {
		
		System.out.println("I am in method");
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//whenvever object is created defualt constructoe will excute 
		
		//ConstructorProgram cp = new ConstructorProgram();
		//ConstructorProgram pc = new ConstructorProgram(2 , 3);
		//ConstructorProgram mc = new ConstructorProgram(2);
		
		ConstructorProgram mt = new ConstructorProgram(); 
		mt.getData();
		
			
		
		
		
		

	}

}
