class Account {
    private String owner;
    private long balance;
    private int id;

    Account(String owner, long balance, int id){
        this.owner = owner;
        this.balance = balance;
        this.id = id;
    }

    public void deposit(long amount){
        if(amount <= 0) {
             throw new IllegalArgumentException("Deposit amount must be positive");

        } else{
            balance += amount;
        }
    }

    public void withdraw(long amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdraw amounts cant be 0 or less");
        } else if (amount > balance){
            throw new IllegalArgumentException("Withdraw amounts cant be greater than balance");
        }else {
            balance -= amount;
        }
    }

    @Override
    public String toString() {
    return "Account{id=" + id
            + ", owner='" + owner + '\''
            + ", balance=" + balance + '}';
    }

}