package practices;

public class EqualsHashCodeEx {
	public static void main(String[] args){  
        String a = "Andrew";  
        String b = "Andrew";  
  
        if(a.equals(b)){   //checking the equality of objects using equals() methods  
            System.out.println("a & b are equal variables, and their respective hashvalues are:" + " "+ a.hashCode() + " & " + b.hashCode());  
          
        }  
  
        String c = "Maria";  
        String d= "Julie";  
  
        if(!c.equals(d)){    //checking  the equality of objects using equals() method  
            System.out.println("\nc & d are Un-equal variables, and their respective hashvalues are:" + " "+ c.hashCode() + " & " + d.hashCode());  
              
        }  
        
        String ab = new String("Pavan");
        String cd = new String("Pavan");
        if(ab==cd){    
            System.out.println("ab & cd are equal variables, and their respective hashvalues are:" + " "+ ab.hashCode() + " & " + cd.hashCode());  
        } else {
			System.out.println("ab & cd are not equal variables, and their respective hashvalues are:" + " "+ ab.hashCode() + " & " + cd.hashCode());
		}
        
        
    }  

}
