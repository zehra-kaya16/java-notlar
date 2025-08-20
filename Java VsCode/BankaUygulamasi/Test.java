package BankaUygulamasi;

public class Test {
    
    public static void main(String[] args) {

        Account account1 = new Account();

        //System.out.println(account1.getEmail());

        Account account2 = new Account("Ahmet Can", "example@gmail.com","37691691");

        //System.out.println(account2.getEmail());
        //System.out.println(account2.getBakiye());

        account2.bilgilerigoster();
        account1.bilgilerigoster();

        // new Account("Ahmet Can", "example@gmail.com", "68998").bilgilerigoster();
    }
}
