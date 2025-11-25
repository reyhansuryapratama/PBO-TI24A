public class Book extends LibraryItem implements Borrowable {

    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

  
    public void showInfo() {
        System.out.println("Book: " + title + " (" + year + ")");
        System.out.println("Author: " + author);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Buku \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku sudah dipinjam.");
        }
    }

    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Buku \"" + title + "\" telah dikembalikan.");
        } else {
            System.out.println("Buku belum dipinjam.");
        }
    }
}
