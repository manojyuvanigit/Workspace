package learn.phase2.SampleMaven;

public class Tyre {

	private String brand, price;

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Tyre(String price) {
		super();
		this.price = price;
	}

	@Override
	public String toString() {
		return "Tyre [brand=" + brand + ", price=" + price + "]";
	}
	
	
}
