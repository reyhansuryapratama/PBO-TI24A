public class Magazine extends LibraryItem implements Borrowable {

    private int edition;

    public Magazine(String title, int year, int edition) {
        super(title, year);
        this.edition = edition;
    }
  
    public void showInfo() {
        System.out.println("Magazine: " + title + " (" + year + ")");
        System.out.println("Edition: " + edition);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Majalah sudah dipinjam.");
        }
    }
    
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Majalah \"" + title + "\" telah dikembalikan.");
        } else {
            System.out.println("Majalah belum dipinjam.");
        }
    }
}
