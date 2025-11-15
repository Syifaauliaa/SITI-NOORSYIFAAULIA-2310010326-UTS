package controller;

import dao.ResepDAO;
import model.Resep;

import java.sql.SQLException;
import java.util.List;


public class ResepController {
    private ResepDAO dao;

    public ResepController() { dao = new ResepDAO(); }

    public List<Resep> getAll() throws SQLException { return dao.getAll(); }

    public void add(String judul, String kategori, String bahan, String langkah) throws Exception {
        if (judul == null || judul.trim().isEmpty()) throw new IllegalArgumentException("Judul harus diisi.");
        if (dao.isDuplicateJudul(judul, null)) throw new IllegalArgumentException("Judul sudah ada.");
        Resep r = new Resep(judul.trim(), kategori, bahan, langkah);
        dao.add(r);
    }

    public void update(int id, String judul, String kategori, String bahan, String langkah) throws Exception {
        if (judul == null || judul.trim().isEmpty()) throw new IllegalArgumentException("Judul harus diisi.");
        if (dao.isDuplicateJudul(judul, id)) throw new IllegalArgumentException("Judul sudah ada.");
        Resep r = new Resep(id, judul.trim(), kategori, bahan, langkah);
        dao.update(r);
    }

    public void delete(int id) throws SQLException { dao.delete(id); }

    public List<Resep> search(String key) throws SQLException { return dao.search(key == null ? "" : key); }
}
