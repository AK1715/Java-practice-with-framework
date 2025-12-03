package Streams.Terminal;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class terminalOperationChallenge {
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

        // Total cost of all book in the book store
//        Double booksCost =  books.stream()
//                .mapToDouble(book -> book.price)
//                .reduce(0, Double::sum);
//        System.out.println(booksCost);


        // Collecting Book into a list of titles
//        List<String> lists = books.stream()
//                .map(b -> b.title)
//                .toList();
//        System.out.println(lists);

        // Grouping by Category
//        Map<String, List<Book>> byCategory = books.stream()
//                .collect(Collectors.groupingBy(bookStringFunction));
//        byCategory.forEach((category, bookList) -> {
//            bookList.forEach(System.out::println);
//        });

        Map<String, List<Book>> byCategory = books.stream()
                .collect(Collectors.groupingBy(Book::getCategory));
        byCategory.forEach((category, bookList) -> {
            bookList.forEach(System.out::println);
        });

    }

    static Function<Book, String> bookStringFunction = new Function<Book, String>() {
        @Override
        public String apply(Book book) {
            return book.category;
        }
    };
}
