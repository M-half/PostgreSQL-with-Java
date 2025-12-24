import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        UserService service = new UserService();

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah User");
            System.out.println("2. Tampilkan User");
            System.out.println("3. Hapus User");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            int pilihan = input.nextInt();
            input.nextLine(); // konsumsi newline

            if (pilihan == 1) {
                System.out.print("Masukkan nama: ");
                String nama = input.nextLine();

                System.out.print("Masukkan email: ");
                String email = input.nextLine();

                service.addUser(nama, email);

            } else if (pilihan == 2) {
                for (String u : service.getAll()) {
                    System.out.println(u);
                }

            } else if (pilihan == 3) {
                System.out.print("Masukkan ID yang ingin dihapus: ");
                int id = input.nextInt();
                service.deleteUser(id);

            } else if (pilihan == 4) {
                System.out.println("Bye...");
                String nama = input.nextLine();
                service.updateUser(nama);
                break;
            }

        }
        input.close();
    }
}
