package OOPsconceps;

public class AustrilainTraffic implements CentralTraffic,contionalTraffic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CentralTraffic a = new AustrilainTraffic();
		a.flashyellow();
		a.redstop();
		a.greengo();
		
		AustrilainTraffic at  = new AustrilainTraffic();
		at.nightwalk();
		
		contionalTraffic ap = new AustrilainTraffic();
		ap.bussymbol();
		

	}
	
	public void nightwalk() {
		
		System.out.println("nightwalk are allowed ");
		
	}

	@Override
	public void greengo() {
		// TODO Auto-generated method stub
		System.out.println("greengo implements");
		
	}

	@Override
	public void redstop() {
		// TODO Auto-generated method stub
		System.out.println("redstop implements");
		
	}

	@Override
	public void flashyellow() {
		// TODO Auto-generated method stub
		System.out.println("flashyellow implements");
		
	}

	@Override
	public void bussymbol() {
		// TODO Auto-generated method stub
		
		System.out.println("bussymbol implements");
		
	}

}
