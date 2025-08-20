package Inheritance_UDEMY;

public class Yonetici extends Calisan{    // SubClass alt class

    private int sorumlu_kisi;   // Extra Ozellik

    public Yonetici(String isim, int maas, String departman, int sorumlu_kisi) {

        /*this.isim = isim;
        this.maas = maas;
        this.departman = departman;*/

        super(isim, maas, departman);

        this.sorumlu_kisi = sorumlu_kisi;
    }

    public void zam_yap(int zam_miktari) {

        System.out.println("Calisanlara "+zam_miktari+" TL zam yapildi.");
    }

    public void bilgilerigoster() {

       /*  System.out.println("Isim : " +getIsim());    //this.getIsim() de diyebiliriz.
        System.out.println("Maas : " +getMaas());
        System.out.println("Departman : " +getDepartman());  */

        super.bilgilerigoster();    // uper metodunu kullanmadan yukaridakilerin yorum satirini silip de yapabiliriz
        System.out.println("Sorumlu kisi sayisi: "+this.sorumlu_kisi);
    }
    
}
