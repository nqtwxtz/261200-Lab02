//680610748 Nattawut Khunwaen
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknow title", "Unknow author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if(price > 0)
            this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price;
    }
    public void updatePrice(double newPrice) {
        if (newPrice > 0)
        this.price = newPrice;
    }
    public void applyDiscount(double discountPercentage) {
        if (discountPercentage > 0.00 && discountPercentage < 100.00) {
            this.price = this.price * (1 - (discountPercentage / 100.0));
            System.out.println("Applied " + discountPercentage + "% discount. Updated price: " + this.price);
        } else {
            System.out.println("Invalid discount percentage (" + discountPercentage + "%). Must be between 0.00 and 100.00.");
        }
    }
}