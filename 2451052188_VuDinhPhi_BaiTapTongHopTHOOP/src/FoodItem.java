
public class FoodItem extends Product{
	private int expiryDays;
	public FoodItem(String productId, String name,int expiryDays, double basePrice, int stockQuantity) {
		super(productId, name, basePrice, stockQuantity);
		this.expiryDays=expiryDays;
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculateFinalPrice() {
		// TODO Auto-generated method stub
		if(expiryDays <=3 ) {
			return getBasePrice() * 0.7;
		}else {
			return getBasePrice();
		}
	}
	
	@Override
	public void dislayInfo() {
		// TODO Auto-generated method stub
		super.dislayInfo();
		System.out.println("So ngay con han su dung: "+expiryDays);
	}
}
