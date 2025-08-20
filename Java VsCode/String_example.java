public class String_example {

    public static void main(String[] args) {

        String mesaj = "Bugun hava cok guzel.";
        System.out.println(mesaj);

        System.out.println("Eleman sayisi = " +mesaj);
       
        //Bir elemana ulasma
        System.out.println("5. eleman = " +mesaj);


        //iki stringi birlestirme
        System.out.println( mesaj.concat(" Yasasin!"));


        // starsWith - endsWith
        System.out.println(mesaj.startsWith("B"));


        //Karakterleri alma 
        char[] karakterler = new char[5];
        mesaj.getChars( 0, 5, karakterler, 0 );
        System.out.println(karakterler);


        //Belirtilen karakterin ya da string'in index no sunu bulma
        System.out.println(mesaj.indexOf('a'));


        //Aramaya en sagdan baslamak icin
        System.out.println(mesaj.lastIndexOf("av"));

    }
    
}
