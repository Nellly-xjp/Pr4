import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Account {
  private double balance;
  private Currency currency;
  private List<Card> cards = new ArrayList<>();

  public Account(double balance, Currency currency) {
    this.balance = balance;
    this.currency = currency;
  }

  public class Card {
    private String number;
    private int cvv;
    private String pin;
    private String expDate;

    public Card(String number, int cvv, String pin, String expDate) {
      this.number = number;
      this.cvv = cvv;
      this.pin = pin;
      this.expDate = expDate;
    }

    public boolean purchase(double price, TransactionLogger logger) {
      if (balance >= price) {
        balance -= price;
        logger.log("Card " + number + " purchased for " + price + " " + currency + " at " + LocalDateTime.now() + ". Remaining balance: " + balance);
        return true;
      } else {
        logger.log("Not enough balance for card " + number + ". Price: " + price + " " + currency + ", balance: " + balance);
        return false;
      }
    }

    public void addBalance(double amount) { balance += amount; }

    @Override
    public String toString() {
      return "Card{" + number + ", balance: " + balance + " " + currency + "}";
    }
  }

  // Метод для створення картки
  public Card createCard(String number, int cvv, String pin, String expDate) {
    Card card = new Card(number, cvv, pin, expDate);
    cards.add(card);
    return card;
  }

  public double getBalance() { return balance; }
  public Currency getCurrency() { return currency; }

  @Override
  public String toString() {
    return "Account{balance=" + balance + " " + currency + ", cards=" + cards.size() + "}";
  }

  public enum Currency { EUR, USD, UAH }
}
