package Streams.Intermediate;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class intermediateDemo {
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

        // 1. Filtering Book cheaper than 300
//        Stream<Book> stream = books.stream()
//                .filter(b -> b.price < 300);
//        stream.forEach(System.out::println);

        // 2. Mapping: Convert book titles to uppercase
//        Stream<String> stream1 = books.stream()
//                .map(Book -> Book.title.toUpperCase());
//        stream1.forEach(System.out::println);

        // 3. Shorting: Books by publication date
//        Stream<Book> stream3 = books.stream()
//                .sorted(Comparator.comparingInt(b -> b.publicationYear));
//        stream3.forEach(System.out::println);

        // 4. distinct: remove duplicate from array
//        Stream<Book> stream4 = books.stream()
//                .distinct();
//        stream4.forEach(System.out::println);


        // 5. Limit: Display only the first 3 books
//        Stream<Book> stream5 = books.stream()
//                .limit(3);
//        stream5.forEach(System.out::println);

        // first 3 publication year of books
//        Stream<Book> stream6 = books.stream()
//                .sorted(Comparator.comparingInt(b->b.publicationYear))
//                .limit(3);
//        stream6.forEach(System.out::println);

        // 6. Skip: skip the first 2 books
        Stream<Book> stream7 = books.stream()
                .skip(2);
        stream7.forEach(System.out::println);
    }


}
