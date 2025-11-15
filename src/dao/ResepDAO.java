package dao;

import database.DatabaseConnection;
import model.Resep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ResepDAO {

    public List<Resep> getAll() throws SQLException {
        List<Resep> list = new ArrayList<>();
        String sql = "SELECT * FROM resep ORDER BY judul";
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Resep(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getString("kategori"),
                        rs.getString("bahan"),
                        rs.getString("langkah")
                ));
            }
        }
        return list;
    }

    public void add(Resep r) throws SQLException {
        String sql = "INSERT INTO resep(judul,kategori,bahan,langkah) VALUES(?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, r.getJudul());
            ps.setString(2, r.getKategori());
            ps.setString(3, r.getBahan());
            ps.setString(4, r.getLangkah());
            ps.executeUpdate();
        }
    }

    public void update(Resep r) throws SQLException {
        String sql = "UPDATE resep SET judul=?, kategori=?, bahan=?, langkah=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, r.getJudul());
            ps.setString(2, r.getKategori());
            ps.setString(3, r.getBahan());
            ps.setString(4, r.getLangkah());
            ps.setInt(5, r.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM resep WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Resep> search(String key) throws SQLException {
        List<Resep> list = new ArrayList<>();
        String sql = "SELECT * FROM resep WHERE judul LIKE ? OR kategori LIKE ? ORDER BY judul";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + key + "%");
            ps.setString(2, "%" + key + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Resep(
                            rs.getInt("id"),
                            rs.getString("judul"),
                            rs.getString("kategori"),
                            rs.getString("bahan"),
                            rs.getString("langkah")
                    ));
                }
            }
        }
        return list;
    }

    public boolean isDuplicateJudul(String judul, Integer excludeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM resep WHERE judul = ?" + (excludeId != null ? " AND id != ?" : "");
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, judul);
            if (excludeId != null) ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }
}
