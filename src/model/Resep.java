package model;


public class Resep extends Entry {
    private String judul;
    private String kategori;
    private String bahan;
    private String langkah;

    public Resep() { super(); }

    public Resep(int id, String judul, String kategori, String bahan, String langkah) {
        super(id);
        this.judul = judul; this.kategori = kategori; this.bahan = bahan; this.langkah = langkah;
    }

    public Resep(String judul, String kategori, String bahan, String langkah) {
        this.judul = judul; this.kategori = kategori; this.bahan = bahan; this.langkah = langkah;
    }

    // getters/setters
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getBahan() { return bahan; }
    public void setBahan(String bahan) { this.bahan = bahan; }

    public String getLangkah() { return langkah; }
    public void setLangkah(String langkah) { this.langkah = langkah; }

    @Override
    public String toString() { return getJudul() + " (" + (getKategori()==null? "-" : getKategori()) + ")"; }

    @Override
    public String getTitle() { return getJudul(); }

    public boolean isComplete() {
        return judul != null && !judul.trim().isEmpty() && kategori != null && !kategori.trim().isEmpty();
    }
}
