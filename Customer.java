
public class Customer {
    private int customerId;
    private String name;
    private String email;
    LinkedList<Review> CustomerReviews;
    LinkedList<Order> CustomerOrders;

    public Customer(int customerId, String name, String email){
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.CustomerReviews = new LinkedList<>();
        this.CustomerOrders  = new LinkedList<>();
    }
    
    
    public void addReview(Review r) {
        if (CustomerReviews.empty()) {
        	CustomerReviews.insert(r);
        } else {
        	CustomerReviews.findfirst();
            while (!CustomerReviews.last()) {
            	CustomerReviews.findnext();
            }
            CustomerReviews.insert(r);
        }
    }
    
    public void addOrder(Order O) {
        if (CustomerOrders.empty()) {
        	CustomerOrders.insert(O);
        } else {
        	CustomerOrders.findfirst();
            while (!CustomerOrders.last()) {
            	CustomerOrders.findnext();
            }
            CustomerOrders.insert(O);
        }
    }
    
    public void displayOrderHistory() {
        System.out.println("Order History for Customer: " + name);
        System.out.println("----------------------------------");

        if (CustomerOrders.empty()) {
            System.out.println("No orders found.");
            return;
        }

        CustomerOrders.findfirst();
        while (true) {
            Order o = CustomerOrders.retrieve();
            o.display(); 

            if (CustomerOrders.last()) break;
            CustomerOrders.findnext();
        }
    }
    public void displayReviews() {
        System.out.println("Reviews for customer: " + name);
        if (CustomerReviews.empty()) {
            System.out.println("No reviews.");
            return;
        }
        CustomerReviews.findfirst();
        while (true) {
            CustomerReviews.retrieve().display();
            if (CustomerReviews.last()) break;
            CustomerReviews.findnext();
        }
    }

    

    public int getCustomerId(){ return customerId; }
    public String getName(){ return name; }
    public String getEmail(){ return email; }
    
    public LinkedList<Review> CustomerReviews(){return CustomerReviews;}
    public LinkedList<Order> CustomerOrders(){return CustomerOrders;}

    public void setName(String n){ this.name = n; }
    public void setEmail(String e){ this.email = e; }



    public void display() {
        System.out.println("Customer [" + customerId + "]");
        System.out.println("  Name  : " + name);
        System.out.println("  Email : " + email);
        System.out.println("----------------------------------");
    }
}
