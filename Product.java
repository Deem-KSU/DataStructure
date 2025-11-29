
public class Product {

	private int productId;
    private String name;
    private double price;
    private int stock;
    LinkedList<Review> productReviews;

    public Product(int productId, String name, double price, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
        productReviews = new LinkedList<>();
    }
    
    
    public void ProductUpdate(String newName, double newPrice, int newStock) {
        name = newName;
        price = newPrice;
    }

    
    public void addReview(Review r) {
        if (productReviews.empty()) {
        	productReviews.insert(r);
        } else {
        	productReviews.findfirst();
            while (!productReviews.last()) {
            	productReviews.findnext();
            }
            productReviews.insert(r);
        }
    }
    
    public double getAverageRating() {
    if (productReviews.empty()) return 0.0;

   	productReviews.findfirst();
   			int sum = 0;
   			int count = 0;

   			while (true) {
	   			sum += productReviews.retrieve().getRating();
       			count++;
       			if (productReviews.last()) break;
       			productReviews.findnext();
   				}

   				return (double) sum / count  ;
    			}
    
    
    public void display() {
        System.out.println("Product [" + productId + "]");
        System.out.println("  Name   : " + name);
        System.out.printf("  Price  : %.2f%n", price);
        System.out.println("  Stock  : " + stock);
        System.out.println("----------------------------------");
    }

    
    	
    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public LinkedList<Review> getProductReviews() {
		return productReviews;
	}


	public void setProductReviews(LinkedList<Review> productReviews) {
		this.productReviews = productReviews;
	}


	public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }



    

}
