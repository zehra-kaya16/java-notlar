public class String_methods {

    public static void main(String[] args) {

        String mesaj = "Bugun hava cok guzel.";
        System.out.println(mesaj);

        // replace() metodu
        System.out.println(mesaj.replace(' ', '-'));


        //substring()
        System.out.println(mesaj.substring(5));
        System.out.println(mesaj.substring(2,4));


        // split() metodu
        for (String kelime : mesaj.split(" ")) {
            System.out.println(kelime);
        }


        // toLowerCase() metodu
        System.out.println(mesaj.toLowerCase());


        // toUpperCase() metodu
        System.out.println(mesaj.toUpperCase());


        // trim() metodu
        String mesaj2 = "      Bugun hava cok guzel.    ";
        System.out.println(mesaj2.trim());
    }
    
}
