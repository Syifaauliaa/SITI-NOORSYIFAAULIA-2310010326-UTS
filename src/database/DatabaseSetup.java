package database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
public class DatabaseSetup {
    public static void init() {
        String sql = "CREATE TABLE IF NOT EXISTS resep ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "judul TEXT NOT NULL,"
                + "kategori TEXT,"
                + "bahan TEXT,"
                + "langkah TEXT"
                + ");";
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement()) {
            st.execute(sql);
            System.out.println("Tabel 'resep' siap.");
        } catch (SQLException ex) {
            System.err.println("Gagal inisialisasi DB: " + ex.getMessage());
        }
    }

    // optional run
    public static void main(String[] args) { init(); }
}
