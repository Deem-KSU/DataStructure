import java.util.Scanner;

public class ECmain {
	public static void main(String[] args) {
	            ECommerceSystem system = new ECommerceSystem();
	            Scanner input = new Scanner(System.in);

	            system.loadAllData(); 

	            boolean running = true;

	            while (running) {
	                System.out.println();
	                System.out.println("════════════════════════════════════════════");
	                System.out.println("        E - C O M M E R C E   M E N U     ");
	                System.out.println("════════════════════════════════════════════");

	                System.out.println(" ── Customers ─────────────────────────────");
	                System.out.println("  [1]  Register new customer");
	                System.out.println("  [2]  View customer order history");
	                System.out.println("  [3]  View all reviews of a customer");
	                System.out.println();

	                System.out.println(" ── Products ──────────────────────────────");
	                System.out.println("  [4]  Add new product");
	                System.out.println("  [5]  Update existing product");
	                System.out.println("  [6]  Delete product");
	                System.out.println("  [7]  Display all products");
	                System.out.println("  [8]  Show out-of-stock products");
	                System.out.println("  [9]  Show average rating for a product");
	                System.out.println("  [10] Show top 3 products by rating");
	                System.out.println();

	                System.out.println(" ── Orders ────────────────────────────────");
	                System.out.println("  [11] Create new order");
	                System.out.println("  [12] Cancel order");
	                System.out.println("  [13] Display all orders");
	                System.out.println("  [14] Display all orders between two dates");
	                System.out.println();

	                System.out.println(" ── Reviews / Analytics ───────────────────");
	                System.out.println("  [15] Add review to product");
	                System.out.println("  [16] Edit existing review");
	                System.out.println("  [17] Common products between two customers (avg > 4)");
	                System.out.println();

	                System.out.println("  [0]  Exit");
	                System.out.print("  Choose option: ");

	                int choice = input.nextInt();
	                input.nextLine();

	                switch (choice) {

	                    // Customers
	                    case 1:
	                        system.customersManager.registerNewCustomer();
	                        break;

	                    case 2:
	                        System.out.print("Enter customer ID: ");
	                        int cidHist = input.nextInt();
	                        input.nextLine();
	                        Customer ch = system.customersManager.findById(cidHist);
	                        if (ch == null) System.out.println("Customer not found.");
	                        else ch.displayOrderHistory();
	                        break;

	                    case 3:
	                    	System.out.println("Enter Customer ID: ");
	                    	int Cid = input.nextInt();
	                        system.customersManager.findById(Cid).displayReviews();
	                        break;

	                    // Products
	                    case 4:
	                        system.addNewProduct();
	                        break;

	                    case 5:
	                        system.updateProduct();
	                        break;

	                    case 6:
	                        system.deleteProduct();
	                        break;

	                    case 7:
	                        system.productsManager.displayAllProducts();
	                        break;

	                    case 8:
	                        system.productsManager.displayOutOfStock();
	                        break;

	                    case 9:
	                        system.productsManager.displayTop3Products();
	                        break;

	                    case 10:
	                        system.productsManager.displayTop3Products();
	                        break;

	                    // Orders
	                    case 11:
	                        system.createOrder();
	                        break;

	                    case 12:
	                    	System.out.println("Enter Order ID:");
	                    	int OrderId = input.nextInt();
	                        system.ordersManager.cancelOrder(OrderId);
	                        break;

	                    case 13:
	                        system.ordersManager.displayAllOrders();
	                        break;

	                    case 14:
	                        System.out.print("Enter start date (YYYY-MM-DD): ");
	                        String s1 = input.next();
	                        System.out.print("Enter end date (YYYY-MM-DD): ");
	                        String s2 = input.next();
	                        input.nextLine();
	                        system.ordersManager.displayOrdersBetween(s1, s2);
	                        break;

	                    case 15:
	                        System.out.print("Enter customer ID: ");
	                        int cid = input.nextInt();

	                        System.out.print("Enter product ID: ");
	                        int pid = input.nextInt();

	                        System.out.print("Enter review ID: ");
	                        int rid = input.nextInt();

	                        System.out.print("Enter rating (1-5): ");
	                        int rating = input.nextInt();
	                        input.nextLine();

	                        System.out.print("Enter comment: ");
							String comment = input.nextLine();

	                        system.addReview(cid, pid, rid, rating, comment);
	                        break;

	                    case 16:
	                        system.editReview();
	                        break;

	                    case 17:
	                    	
	                        System.out.print("Enter first customer ID: ");
	                        int c1 = input.nextInt();
	                        System.out.print("Enter second customer ID: ");
	                        int c2 = input.nextInt();
	                        input.nextLine();
	                        system.displayCommonHighRatedProducts(c1, c2);
	                        break;

	                    case 0:
	                        running = false;
	                        System.out.println("Exiting system... Bye");
	                        break;

	                    default:
	                        System.out.println("Invalid choice, try again.");
	                }
	            }

	            input.close();
	        }



	}
