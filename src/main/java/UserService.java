import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    private Connection conn;

    public UserService() {
        conn = DB.connect();
    }

    public void addUser(String nama, String email) {
        String sql = "INSERT INTO users (nama, email) VALUES (?, ?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nama);
            stmt.setString(2, email);
            stmt.executeUpdate();
            System.out.println("Data berhasil ditambahkan!");
        } catch (Exception e) {
            System.out.println("Error add: " + e.getMessage());
        }
    }

    public List<String> getAll() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, nama, email FROM users";

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String email = rs.getString("email");
                list.add(id + " | " + nama + " | " + email);
            }
        } catch (Exception e) {
            System.out.println("Error getAll: " + e.getMessage());
        }
        return list;
    }

    public void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Data berhasil dihapus!");
        } catch (Exception e) {
            System.out.println("Error delete: " + e.getMessage());
        }
    }

    public void updateUser(String nama){
        String sql = "UPDATE FROM users WHERE nama = ? ";

        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nama);
            stmt.executeUpdate();
        }catch(Exception e){
            System.out.println(e);
        }
        
    }
}
