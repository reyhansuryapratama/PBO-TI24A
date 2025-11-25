public class DigitalMedia extends LibraryItem implements Borrowable {

    private int fileSize;
    private String format;

    public DigitalMedia(String title, int year, int fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + ")");
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Format: " + format);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Media digital \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Media digital sudah dipinjam.");
        }
    }
   
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Media digital \"" + title + "\" telah dikembalikan.");
        } else {
            System.out.println("Media digital belum dipinjam.");
        }
    }
}
