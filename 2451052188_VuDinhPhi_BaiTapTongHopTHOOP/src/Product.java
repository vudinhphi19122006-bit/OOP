
public abstract class Product {
	private String productId;
	private String name;
	private double basePrice;
	private int stockQuantity;
	
	public Product(String productId, String name, double basePrice, int stockQuantity) {
		this.setProductId(productId);
		this.setName(name);
		this.setBasePrice(basePrice);
		this.setStockQuantity(stockQuantity);	
	}
	
	public abstract double calculateFinalPrice();
	
	public void dislayInfo() {
		System.out.println("Ma SP:"+ productId +" - Ten SP:"+name+" - So luong ton:"+stockQuantity+" - Gia ban cuoi cung:"+calculateFinalPrice());
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public int getStockQuantity() {
		if(stockQuantity < 0) {
			stockQuantity =0;
		}
		return stockQuantity;
	}
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}
	public double getBasePrice() {
		if(basePrice <= 0) {
			basePrice = 1000;
		}
		return basePrice;
	}
	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}
	
	
}
