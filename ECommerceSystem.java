
import java.io.*;
import java.util.Scanner;


public class ECommerceSystem {
	public void loadFromCSV(String fileName) {

	    BufferedReader br = null;

	    try {
	        br = new BufferedReader(new FileReader(fileName));
	        String line;

	        while ((line = br.readLine()) != null) {

	            if (line.startsWith("reviewId")) continue; 
	            if (line.trim().isEmpty()) continue;

	            String[] parts = line.split(",");
	            if (parts.length < 5) continue;

	            int reviewId = Integer.parseInt(parts[0].trim());
	            int productId = Integer.parseInt(parts[1].trim());   
	            int customerId = Integer.parseInt(parts[2].trim());  
	            int rating = Integer.parseInt(parts[3].trim());
	            String comment = parts[4].trim();

	            Customer c = customersManager.findById(customerId);
	            Product p = productsManager.findById(productId);

	            if (c == null || p == null) {
	                System.out.println("Review skipped (invalid product or customer)");
	                continue;
	            }

	            Review r = new Review(reviewId, rating, comment, productId);

	            c.addReview(r);
	            p.addReview(r);
	        }

	        System.out.println("Reviews loaded successfully from " + fileName);

	    } catch (Exception e) {
	        System.out.println("Error reading reviews file: " + e.getMessage());
	    } finally {
	        try {
	            if (br != null) br.close();
	        } catch (IOException e) {
	            System.out.println("Error closing reviews file.");
	        }
	    }
	}

		 ProductS productsManager;
	     CustomerS customersManager;
	     OrderS ordersManager;
	     Scanner sc = new Scanner(System.in);


	    public ECommerceSystem() {
	        this.productsManager = new ProductS();
	        this.customersManager = new CustomerS();
	        this.ordersManager = new OrderS();
	    }

	    public void loadAllData() {
	        productsManager.loadFromCSV("prodcuts.csv");
	        customersManager.loadFromCSV("customers.csv");
	        ordersManager.loadFromCSV("orders.csv", customersManager, productsManager);
	        loadFromCSV("reviews.csv");  
	    }

	
	
	    public Order createOrder() {

	        System.out.println("===== Create New Order =====");

	        System.out.print("Enter customer ID: ");
	        int cid = sc.nextInt();
	        sc.nextLine();

	        Customer customer = customersManager.findById(cid);

	        if (customer == null) {
	            System.out.println("Customer not found. Order canceled.");
	            return null;
	        }

	        int orderId ;
	        
	        while (true) {
	            System.out.print("Enter new order ID: ");
	            orderId = sc.nextInt();
	            sc.nextLine();

	            if (ordersManager.findById(orderId) != null) {
	                System.out.println("This Order ID already exists! Enter another one.");
	            } else {
	                break; // ID unique → ممتاز
	            }
	        }

	        System.out.print("Enter order date (YYYY-MM-DD): ");
	        String date = sc.nextLine();

	        LinkedList<Product> selectedProducts = new LinkedList<>();

	        System.out.println("\nEnter product IDs to add to order (-1 to finish):");

	        while (true) {
	            System.out.print("Product ID: ");
	            int pid = sc.nextInt();
	            sc.nextLine();

	            if (pid == -1) break;

	            Product p = productsManager.findById(pid);

	            if (p == null) {
	                System.out.println("Product not found.");
	                continue;
	            }

	            if (p.getStock() <= 0) {
	                System.out.println("Product " + p.getName() + " is out of stock.");
	                continue;
	            }

	            if (selectedProducts.empty()) {
	                selectedProducts.insert(p);
	            } else {
	                selectedProducts.findfirst();
	                while (!selectedProducts.last()) selectedProducts.findnext();
	                selectedProducts.insert(p);
	            }

	            p.setStock(p.getStock() - 1);

	            System.out.println("Added " + p.getName() + " (new stock: " + p.getStock() + ")");
	        }

	        if (selectedProducts.empty()) {
	            System.out.println("No products selected. Order canceled.");
	            return null;
	        }

	        Order o = new Order(orderId, customer,selectedProducts,date,"pending");

	        ordersManager.addOrder(o);

	        customer.addOrder(o);

	        System.out.println("Order created successfully!");
	        System.out.printf("Total price: %.2f\n", o.getTotalPrice());

	        return o;
	    }

	
	    public void addReview(int customerId, int productId,int reviewId, int rating, String comment) {
	        Customer customer = customersManager.findById(customerId);
	        Product product = productsManager.findById(productId);

	        if (customer == null || product == null) {
	            System.out.println("Invalid customer or product ID.");
	            return;
	        }

	        Review review = new Review(reviewId, rating, comment , productId);
	        customer.addReview(review);
	        product.addReview(review);

	        System.out.println("Review added successfully for product: " + product.getName());
	    }
	    
	    public void displayCommonHighRatedProducts(int customerId1, int customerId2) {
	        Customer c1 = customersManager.findById(customerId1);
	        Customer c2 = customersManager.findById(customerId2);

	        if (c1 == null || c2 == null) {
	            System.out.println("Invalid customer ID(s).");
	            return;
	        }

	        LinkedList<Review> reviews1 = c1.CustomerReviews();
	        LinkedList<Review> reviews2 = c2.CustomerReviews();

	        if (reviews1.empty() || reviews2.empty()) {
	            System.out.println("One or both customers have no reviews.");
	            return;
	        }

	        boolean found = false;
	        System.out.println("\nCommon products reviewed by both customers with avg rating > 4:");

	        reviews1.findfirst();
	        while (true) {
	            Review r1 = reviews1.retrieve();
	            Product p1 = findProductByReview(r1);

	            if (p1 != null) {
	                reviews2.findfirst();
	                while (true) {
	                    Review r2 = reviews2.retrieve();
	                    Product p2 = findProductByReview(r2);

	                    if (p2 != null && p1.getProductId() == p2.getProductId()) {
	                        if (p1.getAverageRating() > 4) {
	                            System.out.println(p1.getProductId());
	                            found = true;
	                            break;
	                        }
	                    }

	                    if (reviews2.last()) break;
	                    reviews2.findnext();
	                }
	            }

	            if (reviews1.last()) break;
	            reviews1.findnext();
	        }

	        if (!found) {
	            System.out.println("No common products found with average rating > 4.");
	        }
	    }
	    
	    private Product findProductByReview(Review review) {
	        LinkedList<Product> productsList = productsManager.getProductsList();
	        if (productsList.empty()) return null;

	        productsList.findfirst();
	        while (true) {
	            Product p = productsList.retrieve();
	            LinkedList<Review> productReviews = p.getProductReviews();

	            if (!productReviews.empty()) {
	                productReviews.findfirst();
	                while (true) {
	                    if (productReviews.retrieve() == review)
	                        return p;
	                    if (productReviews.last()) break;
	                    productReviews.findnext();
	                }
	            }

	            if (productsList.last()) break;
	            productsList.findnext();
	        }

	        return null;
	    }
	    
	    
	    
	    public void addNewProduct() {
	        System.out.println("===== Add New Product =====");

	        int id;
	        while (true) {
	            System.out.print("Enter product ID: ");
	            try {
	                id = Integer.parseInt(sc.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid number. Try again.");
	                continue;
	            }

	            if (productsManager.findById(id) != null) {
	                System.out.println("This product ID already exists. Enter another one.");
	            } else {
	                break;
	            }
	        }

	        System.out.print("Enter product name: ");
	        String name = sc.nextLine();

	        double price;
	        while (true) {
	            System.out.print("Enter product price: ");
	            try {
	                price = Double.parseDouble(sc.nextLine());
	                break;
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid price. Try again.");
	            }
	        }

	        int stock;
	        while (true) {
	            System.out.print("Enter product stock: ");
	            try {
	                stock = Integer.parseInt(sc.nextLine());
	                break;
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid stock. Try again.");
	            }
	        }

	        Product p = new Product(id, name, price, stock);

	        productsManager.addProduct(p);

	        System.out.println("Product added successfully.");
	    }

	    
	    public void updateProduct() {
	        System.out.println("===== Update Product =====");
	        System.out.print("Enter product ID to update: ");

	        int id;
	        try {
	            id = Integer.parseInt(sc.nextLine());
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid ID.");
	            return;
	        }

	        Product p = productsManager.findById(id); 
	        if (p == null) {
	            System.out.println("Product not found.");
	            return;
	        }

	        System.out.println("Current product info:");
	        p.display();

	        System.out.print("Enter new name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter new price: ");
	        double price=sc.nextDouble();
	        

	        System.out.print("Enter new stock: ");
	        int stock = sc.nextInt();
	        
	        p.ProductUpdate(name, price, stock); 
	        System.out.println("Product updated successfully.");
	    }
	    
	    public void deleteProduct() {
	        System.out.println("===== Delete Product =====");
	        System.out.print("Enter product ID: ");

	        int id = sc.nextInt();
	        sc.nextLine(); 

	        boolean removed = productsManager.removeProduct(id);

	        if (removed) {
	            System.out.println("Product removed successfully.");
	        } else {
	            System.out.println("Product not found.");
	        }
	    }


		public void editReview() {
	        System.out.println("===== Edit Review =====");

	        System.out.print("Enter customer ID: ");
	        int cid=sc.nextInt();
	        
	        Customer c = customersManager.findById(cid);
	        if (c == null) {
	            System.out.println("Customer not found.");
	            return;
	        }

	        LinkedList<Review> list = c.CustomerReviews();
	        if (list.empty()) {
	            System.out.println("This customer has no reviews.");
	            return;
	        }

	        System.out.println("Customer reviews:");
	        list.findfirst();
	        while (true) {
	            Review r = list.retrieve();
	            r.display();
	            if (list.last()) break;
	            list.findnext();
	        }

	        System.out.print("Enter review ID to edit: ");
	        int rid=sc.nextInt();
	      
	        list.findfirst();
	        Review target = null;
	        while (true) {
	            Review r = list.retrieve();
	            if (r.getReviewId() == rid) {
	                target = r;
	                break;
	            }
	            if (list.last()) break;
	            list.findnext();
	        }

	        if (target == null) {
	            System.out.println("Review not found for this customer.");
	            return;
	        }

	        System.out.print("Enter new rating (1-5): ");
	        int newRating=sc.nextInt();
			sc.nextLine();
	        System.out.print("Enter new comment: ");
	        String newComment = sc.nextLine();

	        target.ReviewUpdate(newRating, newComment);
	        System.out.println("Review updated successfully.");
	    }



}
