import java.util.ArrayList;

abstract class Person {
    protected String name;
    protected String address;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}

class Member extends Person {

    private int id;

    public Member(int id, String name, String address) {
        super(name, address);
        this.id = id;
    }

    public void borrowBook(Book book) {
        System.out.println(name + " meminjam buku: " + book.getTitle());
    }

    public void returnBook(Book book) {
        System.out.println(name + " mengembalikan buku: " + book.getTitle());
    }
}

class Librarian extends Person {

    public Librarian(String name, String address) {
        super(name, address);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
        System.out.println("Librarian menambahkan buku: " + book.getTitle());
    }

    public void removeBook(Library library, Book book) {
        library.removeBook(book);
        System.out.println("Librarian menghapus buku: " + book.getTitle());
    }
}

class Book {

    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getInfo() {
        return "Judul: " + title + " | Penulis: " + author;
    }
}

class Library {

    private String name;
    private ArrayList<Book> books;

    public Library(String name) {
        this.name = name;
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void listBooks() {
        System.out.println("\nDaftar Buku di " + name);
        for (Book book : books) {
            System.out.println(book.getInfo());
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Library library = new Library("Perpustakaan Kampus");

        Librarian librarian = new Librarian("Budi", "Denpasar");

        Book book1 = new Book("Pemrograman Java", "Andi");
        Book book2 = new Book("Struktur Data", "Rina");

        librarian.addBook(library, book1);
        librarian.addBook(library, book2);

        library.listBooks();

        Member member = new Member(1, "Agung", "Bali");

        member.borrowBook(book1);
        member.returnBook(book1);
    }
}