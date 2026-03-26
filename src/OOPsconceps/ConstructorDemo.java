package OOPsconceps;

public class ConstructorDemo {
	
	public ConstructorDemo() {
		
		System.out.println("Iam in Constructor");
		System.out.println("Iam in Constructor class method");
		
	}
	
	//paramaraized constructor
   public ConstructorDemo(int a, int b) {
		
		System.out.println("Iam in paramatrized Constructor");
		int c= a+b;
		System.out.println(c);

		
	}
   
   public ConstructorDemo(String str) {
		
		System.out.println(str);

		
	}
	

	public void getdata() {
		
		System.out.println("Iam in menthod");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ConstructorDemo cd = new ConstructorDemo(2,5);
		ConstructorDemo cd1 = new ConstructorDemo("Anthony");
		ConstructorDemo cd2 = new ConstructorDemo();
		
		

	}

}
