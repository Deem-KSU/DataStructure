

import java.io.*;
import java.util.Scanner;


public class CustomerS {
    private LinkedList<Customer> customersList = new LinkedList<>();
    public static Scanner sc = new Scanner(System.in);

    
    public void loadFromCSV(String fileName) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
              
                if (line.startsWith("customerId")) continue;

                String[] parts = line.split(",");
                if (line.trim().isEmpty()) continue;

                if (parts.length < 3) continue; 

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String email = parts[2].trim();

                Customer c = new Customer(id, name, email);
                addCustomer(c);
            }

            System.out.println("Customers loaded successfully from " + fileName);

        } catch (IOException e) {
            System.out.println(" Error reading customers file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing customer data: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close(); 
                }
            } catch (IOException e) {
                System.out.println(" Error closing the file: " + e.getMessage());
            }
        }
    }
    
    
    public void addCustomer(Customer C) 
	  { 
	      if (customersList.empty()) {
	    	  customersList.insert(C);
	      } 
	      else {
	    	  customersList.findfirst();
	          while (!customersList.last()) {
	        	  customersList.findnext();
	          }
	          customersList.insert(C);
	      }
	  }
    
    
    public Customer findById(int id){
        if (customersList.empty()) return null;
        customersList.findfirst();
        while(true){
            Customer c = customersList.retrieve();
            if (c.getCustomerId()==id) return c;
            if (customersList.last()) break;
            customersList.findnext();
        }
        return null;
    }

    public void registerNewCustomer() {

        System.out.println("===== Register New Customer =====");

        int id;
        while (true) {
            System.out.print("Enter Customer ID: ");
            id = sc.nextInt();
            sc.nextLine(); 

            if (findById(id) != null) {
                System.out.println("❌ This ID already exists. Please enter a different ID.");
            } else {
                break;  
            }
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        addCustomer(new Customer(id, name, email));

        System.out.println("Customer registered successfully!\n");
    }

    public void displayAllCustomers() {
        System.out.println("===== All Customers =====");

        if (customersList.empty()) {
            System.out.println("No customers found.");
            return;
        }

        customersList.findfirst();
        while (true) {
            customersList.retrieve().display();
            if (customersList.last()) break;
            customersList.findnext();
        }
    }

}
