package student;

	class srinuuu implements Cloneable {
     String name;
     String college;
     
     srinuuu(String name,String college){
    	 this.name=name;
    	 this.college =college;
     } 

     @Override
    protected Object clone() throws CloneNotSupportedException {
    	return super.clone();
    }
	}
     public class srinu{
     

public static void main(String[]args) throws CloneNotSupportedException {
	srinuuu i=	new srinuuu ("ramu","hindu");
	srinuuu i1= (srinuuu) i.clone();
	System.out.println(i.name);
	System.out.println(i.college);
	System.out.println("*****************************");
	System.out.println(i1);
	System.out.println(i);
			
     

}
}