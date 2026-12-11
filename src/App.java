class Buah{
    String nama;
    private String warna; 
    Buah(String inputNama, String inputWarna){
       nama = inputNama;
       warna = inputWarna;
    }
    void coba1(){
        System.out.println(nama);
    }
    String coba2(){
        return nama;
    }
    void coba3(String inputNama){
         nama = inputNama;
    }
    String coba4(String inputNama){
        nama= inputNama;
        return nama;
    }

    String getWarna(){
         return  warna;
    }
    
    String setWarna(String setWarnaString){
         return  warna = setWarnaString;
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Buah b1 = new Buah("jambu", "hitam"); 
        b1.nama = "Mangga";
        // b1.warna= "Ijo";
        b1.setWarna("ungu");
         System.out.println(b1.nama);
         System.out.println(b1.getWarna());
    }
}
