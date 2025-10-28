package Q025;

public class ChackingAccount
{
        public int amount;

    public ChackingAccount(int i) {
    }

    public void CheckingAccount(int amount) {
            this.amount = amount;
        }

        public int getAmount() {
            return amount;
        }

        public void changeAmount(int x) {
            amount += x;
        }



}