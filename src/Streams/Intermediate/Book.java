package Streams.Intermediate;

public class Book {
    String title;
    int publicationYear;
    double price;
    String category;

    public Book(String title, int publicationYear, double price, String category){
        this.title = title;
        this.publicationYear = publicationYear;
        this.price = price;
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title = '" + title + '\'' +
                ", publicationYear = " + publicationYear +
                ", price = " + price +
                ", category = '" + category + '\'' +
                '}';
    }
}
