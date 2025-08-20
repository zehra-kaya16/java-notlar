package ATM_Uygulamasi;

public class Main {

    public static void main(String[] args) {

        // Login Class ı kullanici girisini kontrol edecek
        // Hesap Class ı hesap islemlerini yapacak
        // ATM ise atm mizi calistiracak

        ATM atm = new ATM();

        Hesap hesap = new Hesap("Mustafa Murat", "12345", 2000);

        atm.calis(hesap);
        System.out.println("Programdan cikiliyor.");
    }
    
}
