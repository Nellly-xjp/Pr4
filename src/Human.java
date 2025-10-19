import java.util.ArrayList;
import java.util.List;

public class Human {
  private int age;
  private String firstName;
  private String lastName;
  private List<Account.Card> cards = new ArrayList<>();

  public Human(int age, String firstName, String lastName) {
    this.age = age;
    this.firstName = firstName;
    this.lastName = lastName;
  }

  public void addCard(Account.Card card) { cards.add(card); }
  public List<Account.Card> getCards() { return cards; }

  @Override
  public String toString() {
    return firstName + " " + lastName + " | Age: " + age + " | Cards: " + cards.size();
  }
}
