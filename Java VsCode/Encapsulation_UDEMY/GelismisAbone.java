package Encapsulation_UDEMY;

public class GelismisAbone {

    private String isim;
    private int bakiye;
    private String sehir;

    public GelismisAbone(String isim, int bakiye, String sehir) {

        this.isim = isim;

        if(bakiye >= 0 && bakiye <= 120) {
            this.bakiye = bakiye;
        }
        this.sehir = sehir;
    }
    
}
