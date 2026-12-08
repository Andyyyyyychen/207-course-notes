// Chapter 3, question 1. The diagram specifies signatures only.
abstract class Account {
  protected double balance;

  public Account(double balance) {
    this.balance = balance;
  }

  public void deposit(double amount) {
    balance += amount;
  }

  public abstract boolean withdraw(double amount);
}

interface InterestBearing {
  void addInterest();
}

class ChequingAccount extends Account {
  private double overdraftLimit;

  public ChequingAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    if (balance - amount < -overdraftLimit) {
      return false;
    }
    balance -= amount;
    return true;
  }
}

class SavingsAccount extends Account implements InterestBearing {
  private double rate;

  public SavingsAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    if (amount > balance) {
      return false;
    }
    balance -= amount;
    return true;
  }

  @Override
  public void addInterest() {
    deposit(balance * rate);
  }
}
