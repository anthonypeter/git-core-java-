package SpecialKeywords;

public class ThisDemo {
	
	
	int a = 5; // this variable is global variable complect class we are have the access to access this variable inside the method
	//using this keyword
	
	public void getdata() {
		
		
		int a = 6;  //6 is a local varibale the scope only this method block only outside the block is not valid
		int b = a+this.a;
		System.out.println(a);
		System.out.println(this.a);//using this keyword we can access global variable
		System.out.println(b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ThisDemo td = new ThisDemo();
		td.getdata();
		
		

	}

}
