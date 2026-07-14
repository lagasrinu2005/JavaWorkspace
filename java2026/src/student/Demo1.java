package student;

 class Vechile {
        String brand;
        //int price;
       
		Vechile(String brand){
    	this.brand=brand;
    	System.out.println("brand:"+brand);
    	
    }
}
class car extends Vechile{
	int price;
	car(String brand,int price) {
		super(brand);
		this.price=price;
		System.out.println("price:"+price);
		
	}
}
class Electriccar extends car{
	int battery;
	Electriccar(String brand, int price,int battery) {
		super(brand, price);
//		this.brand=brand;
//		this.price=price;
		this.battery=battery;
		System.out.println("battery:"+battery);

	}	
	
}
public class Demo1 {
	public static void main(String[] args) {
		Electriccar e1=new Electriccar("TATA",300000,400);
		System.out.println("brand : "+e1.brand);
	}
}

        
	
	



	


