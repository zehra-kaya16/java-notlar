package ObjeProg1;
public class Test {
    
    public static void main(String[] args) {

        Araba araba1 = new Araba();

        araba1.setModel("Renault");

        System.out.println("Arabanin modeli: "+araba1.getModel());

        araba1.setKapilar(-4);



        // Araba araba2; // Bir tane daha Araba reeransı olusturmak istiyoruz
                      // Ancak bu referanstan bu sefer bir obje üretmeyeceğiz
                      // Bu referns suan hicbir obje gostermiyor
        // araba2.setKapilar(10);
        // Bunu dedigimiz icin hata alırız. Eger bir referansa direkt
        // bir obje atamasi yapmazsak ve bunun metoduna erismeye calisirsak
        // java bize burada bir hata verir.




        /*Araba araba3 = null; // Bu null su anlama geliyor aslinda bu referans
                             // herhangi bir yeri henuz gostermiyor demek.
        araba3.setModel("Reanult");

        Burada yine hata cikar. Bir referansimiz var ancak o referansa
        obje atamasi yapmadan bu referansa erismeye calisiyoruz.
        */
    }
}
