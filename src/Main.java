import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book("Clean Code", 2008, "Robert C. Martin"));
        items.add(new Magazine("National Geographic", 2023, 12));
        items.add(new DigitalMedia("Data Science Series", 2021, 500, "PDF"));

        boolean running = true;

        while (running) {
            System.out.println("\n==== Sistem Perpustakaan ====\n");
            System.out.println("Daftar Item:");
            for (int i = 0; i < items.size(); i++) {
                System.out.print((i + 1) + ". ");
                items.get(i).showInfo();
                System.out.println();
            }

            System.out.print("Pilih item (1/" + items.size() + "): ");
            int pilih = input.nextInt() - 1;

            if (pilih < 0 || pilih >= items.size()) {
                System.out.println("Pilihan tidak valid");
                continue;
            }

            LibraryItem item = items.get(pilih);

            System.out.println("\nAksi:");
            System.out.println("1. Pinjam");
            System.out.println("2. Kembalikan");
            System.out.print("Masukkan pilihan: ");
            int aksi = input.nextInt();

            Borrowable borrowable = (Borrowable) item;

            switch (aksi) {
                case 1:
                    borrowable.borrow();
                    break;
                case 2:
                    borrowable.returnItem();
                    break;
                default:
                    System.out.println("Aksi tidak valid.");
            }

            System.out.println("\nLanjut? (y/n): ");
            String lagi = input.next();
            if (lagi.equalsIgnoreCase("n")) running = false;
        }

        input.close();
    }
}
