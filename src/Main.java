public class Main{
    public static void main(String [] args){
        System.out.println("Welcome to my Bank");
        Account account = new Account("Akash", 20000, 1);
        System.out.println(account + " created!");

        account.deposit(500);
        System.out.println(account + " updated with new amount!");
        try{
            account.withdraw(50000);  // should throw an exception

        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }


        account.withdraw(1000);
        System.out.println(account + " updated with withdraw amount!");
    }

}