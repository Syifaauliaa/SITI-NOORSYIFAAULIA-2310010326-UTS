package model;


public abstract class Entry {
    private int id;
    public Entry() {}
    public Entry(int id) { this.id = id; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public abstract String getTitle();
}
