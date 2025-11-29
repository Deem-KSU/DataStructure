
import java.io.*;

public class OrderS {
    private LinkedList<Order> orders = new LinkedList<>();
   
    public void loadFromCSV(String fileName, CustomerS customersManager, ProductS productsManager) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                if (line.startsWith("orderId")) continue;

                String[] parts = line.split(",");
                if (parts.length < 6) continue;

                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].replace("\"", "").trim();
                }

                int orderId = Integer.parseInt(parts[0]);
                int customerId = Integer.parseInt(parts[1]);
                String[] productIds = parts[2].split(";");
                String orderDate = parts[4];
                String status = parts[5];

                Customer customer = customersManager.findById(customerId);
                if (customer == null) continue;

                LinkedList<Product> productsInOrder = new LinkedList<>();
                for (String pid : productIds) {
                    Product product = productsManager.findById(Integer.parseInt(pid.trim()));
                    if (product != null) {
                        if (productsInOrder.empty()) {
                            productsInOrder.insert(product);
                        } else {
                            productsInOrder.findfirst();
                            while (!productsInOrder.last()) productsInOrder.findnext();
                            productsInOrder.insert(product);
                        }
                    }
                }

                Order o = new Order(orderId, customer, productsInOrder, orderDate, status);
                addOrder(o);
                customer.addOrder(o);
            }

            System.out.println("Orders loaded successfully from " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading orders file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing order data: " + e.getMessage());
        } finally {
            try {
                if (br != null) br.close();
            } catch (IOException e) {
                System.out.println("Error closing the file: " + e.getMessage());
            }
        }
    }


    public void addOrder(Order o) {
        if (orders.empty()) {
        	orders.insert(o);
        } else {
        	orders.findfirst();
            while (!orders.last()) {
            	orders.findnext();
            }
            orders.insert(o);
            
        }
    }
    


    public boolean cancelOrder(int orderId){
        Order o = findById(orderId);
        if (o==null) return false;
        o.setStatus("canceled");
        return true;
    }

    public boolean updateStatus(int orderId, String status){
        Order o = findById(orderId);
        if (o==null) return false;
        o.setStatus(status);
        return true;
    }

  
    public Order findById(int id){
        if (orders.empty()) return null;
        orders.findfirst();
        while(true){
            Order o = orders.retrieve();
            if (o.getOrderId()==id) return o;
            if (orders.last()) break;
            orders.findnext();
        }
        return null;
    }
    public void displayOrdersBetween(String startDate, String endDate) {
        if (orders.empty()) {
            System.out.println("No orders in the system.");
            return;
        }

        boolean found = false;
        System.out.println("\nOrders between " + startDate + " and " + endDate + ":");

        int[] start = parseDate(startDate);
        int[] end = parseDate(endDate);

        orders.findfirst();
        while (true) {
        Order o = orders.retrieve();
        int[] order = parseDate(o.getOrderDate());

        boolean afterStart = compareDates(order, start) >= 0;
        boolean beforeEnd = compareDates(order, end) <= 0;

        if (afterStart && beforeEnd) {
        o.display();
        found = true;
        }

        if (orders.last()) break;
        orders.findnext();
        }


        if (!found) {
            System.out.println("No orders found in the given range.");
        }
    }

    private int[] parseDate(String date) {
    String[] parts;

    if (date.contains("/")) {
        parts = date.split("/");
        int day = Integer.parseInt(parts[0].trim());
        int month = Integer.parseInt(parts[1].trim());
        int year = Integer.parseInt(parts[2].trim());
        return new int[]{day, month, year};
    } else if (date.contains("-")) {
        parts = date.split("-");
        int year = Integer.parseInt(parts[0].trim());
        int month = Integer.parseInt(parts[1].trim());
        int day = Integer.parseInt(parts[2].trim());
        return new int[]{day, month, year};
    } else {
        System.out.println("Unsupported date format: " + date);
        return new int[]{0, 0, 0};
    }
}


    private int compareDates(int[] d1, int[] d2) {
        if (d1[2] != d2[2]) return d1[2] - d2[2];
        if (d1[1] != d2[1]) return d1[1] - d2[1];
        return d1[0] - d2[0];
    }
    
    
    

    
    public void displayAllOrders() {
        System.out.println("===== All Orders =====");

        if (orders.empty()) {
            System.out.println("No orders found.");
            return;
        }

        orders.findfirst();
        while (true) {
            orders.retrieve().display();
            if (orders.last()) break;
            orders.findnext();
        }
    }

    
}