
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ProductS {
	

    private AVLTree<Product> productsTree = new AVLTree<>();

    //private LinkedList<Product> ProductsList = new LinkedList<>();

    public void loadFromCSV(String fileName) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                
                if (line.startsWith("productId")) continue;

                String[] parts = line.split(",");
                if (parts.length < 4) continue; 

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                double price = Double.parseDouble(parts[2].trim());
                int stock = Integer.parseInt(parts[3].trim());

                Product p = new Product(id, name, price, stock);
                addProduct(p);
            }

            System.out.println("Products loaded successfully from " + fileName);
        } catch (IOException e) {
            System.out.println(" Error reading products file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(" Error parsing product data: " + e.getMessage());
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
    

    public void addProduct(Product P) 
	  { 
	    if(productsTree.insert(P.getProductId(), P))
            System.out.println("Added");
          else
            System.out.println("The Product Already Exist");
        /*if (ProductsList.empty()) {
	    	  ProductsList.insert(P);
	      } 
	      else {
	    	  ProductsList.findfirst();
	          while (!ProductsList.last()) {
	        	  ProductsList.findnext();
	          }
	          ProductsList.insert(P);
	      }*/
	  }
    

    public boolean removeProduct(int productId) {
        if(productsTree.removeKey(productId))
            return true;

        return false;
        /*Product found = findById(productId);
    if (found == null) return false;
    ProductsList.remove();
    return true;*/
}
  
  

    public Product findById(int productId) {
       
       if(productsTree.findkey(productId))
            productsTree.retrieve();

        return null;  
        /*if (ProductsList.empty()) return null;

        ProductsList.findfirst();
           while (true) {
            if (ProductsList.retrieve().getProductId() == productId)
                return ProductsList.retrieve();
            if (ProductsList.last()) break;
            ProductsList.findnext();
        }
        return null;*/
    }

   
    /*public Product findByName(String name) {
        if (ProductsList.empty()) return null;

        ProductsList.findfirst();
           while (true) {
             Product p = ProductsList.retrieve();
            if (p.getName().equalsIgnoreCase(name))
                return p;
            if (ProductsList.last()) break;
            ProductsList.findnext();
        }
        return null;
       
    }
    
    
    public void displayOutOfStock() {              
         if (ProductsList.empty()){
             System.out.println("no products exist");        
         }
        else{
             boolean found = false;
             System.out.println("Out of Stock Products:");
             ProductsList.findfirst();
           while(true){
              if (ProductsList.retrieve().getStock()==0)
              {
            	  ProductsList.retrieve().display();
                   found=true;
              }
               if (ProductsList.last())
                   break;
               else
            	   ProductsList.findnext();
         }
            if (!found) System.out.println("All products in stock");
       }
     
    }*/
    

    
    public void displayTop3Products() {
        if (productsTree.empty()) {
            System.out.println("No products available.");
            return;
        }
        Product max1 = null, max2 = null, max3 = null;
        productsTree.findroot();
        while (true) {
            Product cur = ProductsList.retrieve();
            double avg = cur.getAverageRating();
            if (max1 == null || avg > max1.getAverageRating()) {
                max3 = max2;
                max2 = max1;
                max1 = cur;
            } else if (max2 == null || avg > max2.getAverageRating()) {
                max3 = max2;
                max2 = cur;
            } else if (max3 == null || avg > max3.getAverageRating()) {
                max3 = cur;
            }
            if (ProductsList.last()) break;
            ProductsList.findnext();
        }
        System.out.println("\n Top 3 Products:");

        if (max1 != null) System.out.printf("1) %s (%.2f)%n", max1.getName(), max1.getAverageRating());
        if (max2 != null) System.out.printf("2) %s (%.2f)%n", max2.getName(), max2.getAverageRating());
        if (max3 != null) System.out.printf("3) %s (%.2f)%n", max3.getName(), max3.getAverageRating());
        if (max1 == null || max2 == null || max3 == null) {
            System.out.println("Not enough products with ratings.");
        }

        System.out.println("-----------------------------------");
    }

    public void displayAllProducts() {
        System.out.println("===== All Products =====");

        if (ProductsList.empty()) {
            System.out.println("No products found.");
            return;
        }

        ProductsList.findfirst();
        while (true) {
            ProductsList.retrieve().display();
            if (ProductsList.last()) break;
            ProductsList.findnext();
        }
    }

	public LinkedList<Product> getProductsList() {
		return ProductsList;
	}

	public void setProductsList(LinkedList<Product> productsList) {
		ProductsList = productsList;
	}



   
}
