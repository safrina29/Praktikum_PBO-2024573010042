package modul_4;

public class Mahasiswa {
   //atribut/field (private untuk encapsulation)
   private String nama;
    private String nim;
    private String jurusan;

    //constructor dengan parameter
    public Mahasiswa(String nama, String nim, String jurusan){
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
    }

    //getter methods
    public String getNama(){
        return nama;
    }

    public String getNim(){
        return nim;
    }

    public String getJurusan(){
        return jurusan;
    }
}
