package Q025;

public class Runme {
    public static void main(String[] args)
    {
        ChackingAccount acct = new ChackingAccount ((int) (Math.random() * 1000));
        //line n1
        //acct.amount = 0;//D
        //acct.changeAmount(-acct.amount);//G
        acct.changeAmount(-acct.getAmount());//H
        System.out.println(acct.getAmount());
    }
}
