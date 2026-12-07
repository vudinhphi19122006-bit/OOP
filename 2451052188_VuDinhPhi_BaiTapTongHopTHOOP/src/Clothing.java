
public class Clothing extends Product implements Discountable{
	private String[] size = {"S","M","L","XL"};
	private String material;

	public Clothing(String productId, String name,String size,String material, double basePrice, int stockQuantity) {
		super(productId, name, basePrice, stockQuantity);
		this.material =material;
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculateFinalPrice() {
		// TODO Auto-generated method stub
		if(size.equals("XL")) {
			return getBasePrice() +30000;
		}else {
			return getBasePrice();
		}
	}
	
	@Override
	public double applyDiscount(double percent) {
		// TODO Auto-generated method stub
		if(percent <0) {
			percent = 0;
		}else if(percent >50) {
			percent =50;
		}
		
		return calculateFinalPrice() * (1-(percent/100));
	}
	
	@Override
	public void dislayInfo() {
		// TODO Auto-generated method stub
		super.dislayInfo();
		System.out.println("Kinh co:"+size+" - Chat lieu:"+material);
		
	}
	
}
