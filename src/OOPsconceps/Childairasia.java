package OOPsconceps;

public class Childairasia  extends ParentAircraft{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Childairasia cc = new Childairasia();
		cc.engine();
		cc.saftyguidlines();
		cc.planecoluor();

	}

	@Override
	public void planecoluor() {
		// TODO Auto-generated method stub
		
		System.out.println("colour of the plan is yellow");
		
	}

}
