package Streams.Intermediate;

import java.util.Arrays;
import java.util.List;

public class BookStoreChallenge {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book("The Alchemist", 1988, 299.00, "Fiction"),
                new Book("Clean Code", 2008, 450.50, "Programming"),
                new Book("Atomic Habits", 2018, 399.00, "Self-Help"),
                new Book("The Psychology of Money", 2020, 350.00, "Finance"),
                new Book("Rich Dad Poor Dad", 1997, 250.00, "Finance"),
                new Book("Harry Potter and the Sorcerer's Stone", 1997, 499.00, "Fantasy"),
                new Book("Java: The Complete Reference", 2018, 950.00, "Programming"),
                new Book("Java: The Complete Reference", 2018, 950.00, "Programming"),
                new Book("Think and Grow Rich", 1937, 199.00, "Self-Help"),
                new Book("Wings of Fire", 1999, 299.00, "Biography"),
                new Book("The Power of Your Subconscious Mind", 1963, 299.00, "Self-Help")
        );

        /*
        1). Discount Books: the bookstore is planning a sale.
            Identify the all book that are provide over 300
        */
//        System.out.println("****** Discount Books that are provide over 300 ******");
//        Stream<Book>  discount = books.stream()
//                .filter(b -> b.price > 300);
//        discount.forEach(book -> System.out.println("Discounted Books :- "+ book));

        /*
        2). Classic Collection: The bookstore is launching a classic collection
            Identify and display books that were published before the year 2000.
        */
//        System.out.println("****** All the Books launching before the year of 2000 ******");
//        Stream<Book> oldBook = books.stream()
//                .filter(b->b.publicationYear < 2000);
//        oldBook.forEach(System.out::println);


        /*
        3). Upcoming Titles: Generate a list of future books titles for the next year
            by adding the suffix "Coming Soon" to all the current titles.
         */
//        Stream<String> UpcomingBook = books.stream()
//                .map(b->b.title + "(Coming Soon)");
//        UpcomingBook.forEach(System.out::println);

        /*
        4). Sort by Price: The bookstore want to print price tag for all the books
            Display the books sorted by their prices in ascending order.
         */
//        Stream<Book> sortBook = books.stream()
//                .sorted(Comparator.comparingDouble(b->b.price));
//        sortBook.forEach(System.out::println);

        /*
        5). Rare Books: The bookstore believes there might be rare books in the
            collection. A rare book is one where the title has more than 20 characters
            Identify and display these books
         */
//        Stream<Book> rareBook = books.stream()
//                .filter(b -> b.title.length() > 20);
//        rareBook.forEach(System.out::println);


    }
}
