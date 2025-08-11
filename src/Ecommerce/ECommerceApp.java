package Ecommerce;

public class ECommerceApp {

	public static void main(String[] args) {
		Product p1 = new Product("Laptop", 45000.00);
		Product p2 = new Product("Mobile", 15000.00);
		Product p3 = new Product("Headphones", 200.00);
		ShoppingCart cart = new ShoppingCart();
        cart.addProduct(p1, 1);
        cart.addProduct(p2, 2);
        cart.addProduct(p3, 3);
        cart.generateOrderSummary();
		
		
	}

}
