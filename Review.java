
public class Review {
    private int reviewId;
    private int productId;
    private int rating;
    private String comment;
    
    public Review(int reviewId, int rating, String comment,int productId) {
        this.reviewId = reviewId;
        this.rating = rating;
        this.comment = comment;
        this.productId=productId;
    }

    
    public void ReviewUpdate(int newrating, String newcomment) {
    	rating = newrating;
    	comment = newcomment;	
   }
    
    
    public void display() {
        System.out.println("Review [" + reviewId + "]");
        System.out.println("  Product : " + productId);
        System.out.println("  Rating  : " + rating + "/5");
        System.out.println("  Comment : " + comment);
        System.out.println("----------------------------------");
    }
  
   public int getReviewId() { return reviewId; }
   public int getProductId() { return productId; }
   public int getRating() { return rating; }
   public String getComment() { return comment; }
   public void setRating(int rating) { this.rating = rating;}
   public void setComment(String comment) { this.comment = comment;}



}
