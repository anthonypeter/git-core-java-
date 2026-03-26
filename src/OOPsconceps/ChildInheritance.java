package OOPsconceps;

public class ChildInheritance extends ParentInheritance {

	
	
	public void engine() {
		
		System.out.println("This is new engine model bike");
	}
	
	public void colour() {
		
		System.out.println(colour);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildInheritance ci = new ChildInheritance();
		ci.audiosystem();
		ci.breake();
		ci.gear();
		ci.engine();
		ci.colour(); //we can use class object varibales in child class with inherites the properies of parent class

	}

}
