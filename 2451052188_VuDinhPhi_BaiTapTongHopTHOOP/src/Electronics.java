
public class Electronics extends Product implements Discountable, WarrantyCapable{

	private String brand;
	private int warrantyMonths;
	private double ecoTax;

	public Electronics(String productId, String name,String brand, int warrantyMonths, double ecoTax, double basePrice, int stockQuantity) {
		super(productId, name, basePrice, stockQuantity);
		this.brand=brand;
		this.warrantyMonths=warrantyMonths;
		this.ecoTax=ecoTax;
		// TODO Auto-generated constructor stub
	}
	@Override
	public double calculateFinalPrice() {
		// TODO Auto-generated method stub
		return getBasePrice()+ecoTax;
	}
	
	public double calculateFinalPrice(boolean includeGiftWrap) {
		if (includeGiftWrap == true) {
			return calculateFinalPrice() +50000;
		}else {
			return calculateFinalPrice();
		}
	}
	
	@Override
	public double applyDiscount(double percent) {
		// TODO Auto-generated method stub
		if(percent <0) {
			percent = 0;
		}else if(percent >20) {
			percent =20;
		}
		
		return calculateFinalPrice() * (1-(percent/100));
	}
	
	@Override
	public int getWarrantyMonths() {
		// TODO Auto-generated method stub
		return warrantyMonths;
	}
	
	@Override
	public void showWarrantyPolicy() {
		// TODO Auto-generated method stub
		System.out.println("San pham: "+getName()+" hang "+brand+" duoc bai hanh chinh hang: "+warrantyMonths+" thang.");
	}
	
	@Override
	public void dislayInfo() {
		// TODO Auto-generated method stub
		super.dislayInfo();
		System.out.println("Thuong hieu: "+ brand);
	}
}
