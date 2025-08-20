import java.util.Scanner;
public class HesapMakinesi {

    public static int Plus(int x, int y, int z) {
        return x+y+z;
    }

    public static int Plus(int x, int y) {
        return x+y;
    }

    public static int Carp(int x, int y, int z) {
        return x*y*z;
    }

    public static int Carp(int x, int y) {
        return x*y;
    }

    public static int Cikar(int x, int y) {
        return x-y;
    }

    public static double Bol(int x, int y) {
        return (double)x/y;
    }

    
     
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            String islemler = "1. Toplama Islemi\n"
                             +"2. Cikarma Islemi\n"
                             +"3. Carpma Islemi\n"
                             +"4. Bolme Islemi\n"
                             +"Cikis icin q'ya basin";
            System.out.println("******************");
            System.out.println(islemler);
            System.out.println("******************");

            while(true) {

                System.out.print("İslemi seciniz: ");
                String islem = scanner.nextLine();

                if (islem.equals("q")) {

                    System.out.println("Programdan cikiliyor");
                    break;
                }
                else if (islem.equals("1")) {
                    System.out.print("Kac deger toplayacaksiniz? (2 veya 3)");

                    int kacsayi = scanner.nextInt();

                    if (kacsayi == 2) {
                        System.out.print("a: ");
                        int a = scanner.nextInt();
                        System.out.print("b: ");
                        int b = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Girilen sayilarin toplamlari: "+(Plus(a,b)));
                    }
                    else if (kacsayi == 3) {
                        System.out.print("a: ");
                        int a = scanner.nextInt();
                        System.out.print("b: ");
                        int b = scanner.nextInt();
                        System.out.print("c: ");
                        int c = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Girilen sayilarin toplamlari: "+(Plus(a,b,c)));
                    }
                    else {
                        System.out.println("Bunun icin uygun metot bulunmuyor.");
                    }
                }
                else if( islem.equals("2")) {
                    System.out.print("a: ");
                    int a = scanner.nextInt();
                    System.out.print("b: ");
                    int b = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Girilen Sayilarin Farklari: "+ Cikar(a,b));
                }
                else if (islem.equals("3")) {
                    System.out.print("Kac deger carpacaksiniz? (2 veya 3)");

                    int kacsayi = scanner.nextInt();

                    if (kacsayi == 2) {
                        System.out.print("a: ");
                        int a = scanner.nextInt();
                        System.out.print("b: ");
                        int b = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Girilen sayilarin carpimlari: "+(Carp(a,b)));
                    }
                    else if (kacsayi == 3) {
                        System.out.print("a: ");
                        int a = scanner.nextInt();
                        System.out.print("b: ");
                        int b = scanner.nextInt();
                        System.out.print("c: ");
                        int c = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Girilen sayilarin carpimlari: "+(Carp(a,b,c)));
                    }
                    else {
                        System.out.println("Bunun icin uygun metot bulunmuyor.");
                    }

                }
                else if (islem.equals("4")) {
                    System.out.print("a: ");
                    int a = scanner.nextInt();
                    System.out.print("b: ");
                    int b = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Girilen Sayilarin Bolumu: "+ Bol(a,b));
                }
                else {
                    System.out.println("Gecersiz islem");
                }
            }
        }


    }
}    

