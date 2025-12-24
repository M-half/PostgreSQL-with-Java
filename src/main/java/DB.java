import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    public static Connection connect() {
        try {
            Class.forName("org.postgresql.Driver"); // WAJIB
            return DriverManager.getConnection("jdbc:postgresql://localhost:5432/belajar_java", "postgres", "12345678");
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
