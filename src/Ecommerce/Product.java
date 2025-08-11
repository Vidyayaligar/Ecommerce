package Ecommerce;
import java.util.*;
public class Product {
	String name;
	double price;
	Product(String name, double price){
		this.name = name;
		this.price = price;
		}
	}
class CartItem {
	Product Product;
	int quantity;

	CartItem(Product Product, int quantity)
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			{
		this.Product = Product;
		this.quantity = quantity;
	}
	double getTotalPrice() {
		return Product.price*quantity;
		}
	}
class ShoppingCart {
	private static final CartItem[] CartItem = null;
	List<CartItem> CartItems;
	ShoppingCart(){
		CartItems = new ArrayList<>();
	}
	void addProduct(Product Product, int quantity) {
		for(CartItem item : CartItems) {
			if(item.Product.name.equals(Product.name)) {
				item.quantity += y-quantity;
				return;
				}
			}
		CartItems.add(new CartItem(Product, quantity));
	}
	void generateOrderSummary() {
		System.out.println("Order Summary");
		System.out.printf("%-15s %-10s %-10s %-10s\n","product","quantity","price","total");
		double grandTotal = 0.0;
		for(CartItem item : CartItem ) {
			double total = item.getTotalPrice();
			grandTotal += total;
			System.out.printf("%-15s %-10d %-10.2f %-10.2f\n",
					item.Product.name, item.quantity,
					item.Product.price,total);
			}
		System.out.println("   ");
		System.out.printf("Grand Total: %.2f\n", grandTotal);
	}
}
