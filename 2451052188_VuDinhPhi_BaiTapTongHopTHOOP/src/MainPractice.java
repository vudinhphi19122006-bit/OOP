import java.util.ArrayList;


public class MainPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Product> products = new ArrayList<>();
		products.add(new Electronics("E01", "Laptop", "Dell", 10, 10000, 10000000, 34));
		products.add(new Electronics("E02", "Iphone13", "Apple", 6, 20000, 13000000, 22));
		products.add(new Clothing("C01", "Ao", "XL", "coton", 250000, 12));
		products.add(new Clothing("C02", "Quan", "S", "jean", 540000, 4));
		products.add(new FoodItem("F01", "Salad", 1, 10000, 10));
		products.add(new FoodItem("F02", "Tao", 7, 50000, 20));
	
		int totalStockQuantityPrice = 0;
		for(Product product: products) {
		product.dislayInfo();
		
		totalStockQuantityPrice += (product.getStockQuantity() * product.calculateFinalPrice());
		}
		
		System.out.println("Tong gia tri hang hoa ton kho: "+totalStockQuantityPrice);
		
		System.out.println("======================================================================");
		for(Product invproduct: products) {
			if(invproduct instanceof WarrantyCapable) {
				invproduct.dislayInfo();
				((Electronics) invproduct).showWarrantyPolicy();
			}else if(invproduct instanceof Discountable) {
				invproduct.dislayInfo();
				((Discountable) invproduct).applyDiscount(25);
			}else if(invproduct instanceof Electronics ) {
			}
		}
		
		
	}
}
