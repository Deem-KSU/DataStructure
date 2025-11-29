
public class Order {
    private int orderId;
    private Customer customer;
    private String status;
    private String orderDate;
    private double totalPrice; 
    private LinkedList<Product> Products = new LinkedList<>();

    
    public Order (int orderId, Customer customer, LinkedList<Product> productsList, String orderDate, String status) {
        this.orderId = orderId;
        this.customer = customer;
        this.Products = productsList;
        this.orderDate = orderDate;
        this.status = status;
        totalPrice = 0.0;

        if (!productsList.empty()) {
    productsList.findfirst();
    while (true) {
    	totalPrice += productsList.retrieve().getPrice();
        if (productsList.last()) break;
        productsList.findnext();
    }
}
    }
    
    
    public void display() {
        System.out.println("Order [" + orderId + "]");
        System.out.println("  Customer : " + customer.getCustomerId());
        System.out.println("  Status   : " + status);
        System.out.println("  Date     : " + orderDate);
        System.out.printf("  Total    : %.2f%n", totalPrice);
        System.out.println("  Products :");

        if (Products.empty()) {
            System.out.println("(No products in this order)");
        } else {
            Products.findfirst();
            while (true) {
                Product p = Products.retrieve();
                System.out.printf("    -> %s (ID:%d, %.2f SR)%n", p.getName(), p.getProductId(), p.getPrice());
                if (Products.last()) break;
                Products.findnext();
            }
        }

        System.out.println("----------------------------------");
    }

    
    
    public int getOrderId(){ return orderId; }
    public Customer getCustomerId(){ return customer; }
    public String getStatus(){ return status; }
    public void setStatus(String s){ this.status = s; }
    public double getTotalPrice(){ return totalPrice; }
    public void setTotalPrice(double TotalPrice){ totalPrice = TotalPrice; }
    public String getOrderdate() {return orderDate;}

	public String getOrderDate() {
		return orderDate;
	}

}




