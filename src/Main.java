import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {

    Human john = new Human(25, "Nelly", "Tyrkanych");
    Human vasya = new Human(30, "Vasya", "Koi");

    Account johnAccount = new Account(1000, Account.Currency.EUR);
    Account vasyaAccount = new Account(2000, Account.Currency.USD);

    john.addCard(johnAccount.createCard("1111-2222-3333-4444", 123, "4321", "12/25"));
    vasya.addCard(vasyaAccount.createCard("5555-6666-7777-8888", 456, "9876", "11/24"));

    List<Product> products = new ArrayList<>();
    products.add(new Product("Apple", 100));
    products.add(new Product("Banana", 200));
    products.add(new Product("Pear", 300));

    Account.Card johnCard = john.getCards().get(0);
    Product apple = products.get(0);


    TransactionLogger logger = new TransactionLogger() {
      @Override
      public void log(String message) {
        System.out.println("[TRANSACTION] " + message);
      }
    };

    if (johnCard.purchase(apple.getPrice(), logger)) {
      System.out.println(john);
      System.out.println(johnAccount);
    }
  }
}
