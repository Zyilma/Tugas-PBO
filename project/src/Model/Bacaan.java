package src.Model;

public class Bacaan {
    private int id;
    private String judul;
    private String kategori;
    private String status;
    private double rating;
    private int progres;

    public Bacaan(int id, String judul, String kategori, String status, double rating, int progres) {
        this.id = id;
        this.judul = judul;
        this.kategori = kategori;
        this.status = status;
        this.rating = rating;
        this.progres = progres;
    }

    public Bacaan(String judul, String kategori, String status, double rating, int progres) {
        this(0, judul, kategori, status, rating, progres);
    }

    public int getId()          { return id; }
    public String getJudul()    { return judul; }
    public String getKategori() { return kategori; }
    public String getStatus()   { return status; }
    public double getRating()   { return rating; }
    public int getProgres()     { return progres; }

    public void setId(int id)            { this.id = id; }
    public void setStatus(String status) { this.status = status; }
    public void setProgres(int progres)  { this.progres = progres; }
    public void setRating(double rating) { this.rating = rating; }
}
