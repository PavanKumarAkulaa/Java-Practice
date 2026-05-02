package in.pavan.java.interfaceexample;

//import javax.activation.CommandObject;

public class Programming implements Language{

	@Override
	public void getType(String name) {
		System.out.println("Programming language is ::" + name);
		
	}

	@Override
	public void getVersion(Double version) {
		System.out.println("Programming version :: " + version);
		
	}
	

}
