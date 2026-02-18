package objectmethodpkg;

public class CarDetails {
	String model,color,brand;
	
	public static void main(String[] args) {
		CarDetails obj1=new CarDetails();
		obj1.model="fortuner";
		obj1.color="black";
		obj1.brand="toyota";
		obj1.CarDetailsDisplay();
		
		CarDetails obj2=new CarDetails();
		obj2.model="creta";
		obj2.color="white";
		obj2.brand="hyundai";
		obj2.CarDetailsDisplay();
	}
	
	public void CarDetailsDisplay() {
		System.out.println(model);
		System.out.println(color);
		System.out.println(brand);
	}
}
