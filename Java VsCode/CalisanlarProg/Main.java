package CalisanlarProg;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

    try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("Calisanlar Programina Hosgeldiniz");

        String islemler = "Islemler...\n"
                        + "1. Yazilimci Islemleri\n"
                        + "2. Yonetici Islemleri\n"
                        + "Cikis Icin q'ya basin";
        System.out.println("****************************");
        System.out.println(islemler);
        System.out.println("****************************");


        while(true) {
            System.out.print("Islemi Seciniz : ");
            String islem = scanner.nextLine();

            if(islem.equals("q")) {
                System.out.println("Programdan cikiliyor");
                break;
            }
            else if(islem.equals("1")){
                Yazilimci yazilimci = new Yazilimci("Mustafa Murat", "Coskun", 567, "Python, C, Java");
                String yazilimci_islem = "1. Format At\n"
                                        +"2. Bilgileri Goster\n"
                                        +"Cikis Icin q'ya basin";
                System.out.println(yazilimci_islem);
                while(true) {

                    System.out.print("Islemi Seciniz : ");
                    String y_islem = scanner.nextLine();

                    if(y_islem.equals("q")) {
                        System.out.println("Yazilimci Islemlerinden Cikiliyor.");
                        break;
                    }
                    else if(y_islem.equals("1")) {
                        System.out.print("Isletim istemi : ");
                        String isletim_sistemi = scanner.nextLine();
                        yazilimci.formatAt(isletim_sistemi);
                    }
                    else if(y_islem.equals("2")) {

                        yazilimci.bilgileriGoster();
                    }
                    else {
                        System.out.println("Gecersiz Yazilimci Islemi");
                    }

                }
            }
            else if(islem.equals("2")) {
                Yonetici yonetici = new Yonetici("Serhat", "SAY", 123, 10);
                
                String yonetici_islem = "Yonetici Islemleri\n"
                                        + "1. Zam Yap\n"
                                        + "2. Bilgileri Goster\n"
                                        + "Cikis icin q'ya basin";
                System.out.println(yonetici_islem);

                while(true) {

                    System.out.println("Islemi Seciniz: ");
                    String y_islem = scanner.nextLine();

                    if(y_islem.equals("q")) {
                        System.out.println("Yonetici Islemlerinden Cikiliyor");
                        break;
                    }
                    else if(y_islem.equals("1")) {
                        System.out.print("Yoneticinin ne kadar zam yapmasini istiyorsunuz : ");
                        int zamMiktari = scanner.nextInt();
                        scanner.nextLine();
                        yonetici.zamYap(zamMiktari);
                    }
                    else if(y_islem.equals("2")) {
                        yonetici.bilgileriGoster();
                    }
                    else {
                        System.out.println("Gecersiz Yonetici Islemi");
                    }
                }
                
            }
            else {
                System.out.println("Gecersiz islem.");
            }
        }
    }

}

}