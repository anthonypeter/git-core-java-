package SpecialKeywords;

public class ChildClass extends ParentClass {
	
	String Name = "Lawrence";
	
	public ChildClass() {
		super(); //when we call parent call constructor this should be in first line
		System.out.println("I am child class constructor");
		
	}
	public void getstringdate() {

		System.out.println(Name);
		System.out.println(super.Name);
	}
	
	public void getdate() {
		super.getdata();
		System.out.println("I am child class1");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		ChildClass cc = new ChildClass();
		cc.getdate();
		cc.getstringdate();
	
	
		
		
  
	}

}
