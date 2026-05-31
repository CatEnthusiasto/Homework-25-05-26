public class Main {
    void main() {
        Author author1 = new Author("Lev", "Tolstoi");
        Book book1 = new Book("War and Peace", author1, 1873);
        System.out.println(author1);

        Author author2 = new Author("Nikolai", "Gogol");
        Book book2 = new Book("Peacetown", author2, 1835);
        System.out.println(book2);

        book2.setPublishYear(1840);
        System.out.println(book2);
    }
}
