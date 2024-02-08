package model.persistence;

import java.util.ArrayList;
import model.Context;
import model.Item;
import model.Member;
import model.SearchCriteria;
import model.Time;
import model.enums.ItemType;
import model.modeltypes.Email;
import model.modeltypes.ItemName;
import model.modeltypes.Name;
import model.modeltypes.PhoneNumber;
import model.modeltypes.ShortDescription;
import model.strategies.CostSearchStrategy;
import model.strategies.NameSearchStrategy;

/**
 * HardCodedData class.
 */
public class HardCodedData<T> implements Persistence {
  private ArrayList<Member> members = new ArrayList<Member>();
  private ArrayList<Item> items = new ArrayList<Item>();

  public ArrayList<Member> getMembers() {
    return new ArrayList<Member>(members);
  }

  public ArrayList<Item> getItems() {
    return new ArrayList<Item>(items);
  }

  /**
   * load all HardCoded data method.
   */
  public void loadData() {
    Time time = new Time();
    // Person 1
    Name person1Name = new Name("Greger", "Adamsson");
    Email person1Email = new Email("Greger@Adamsson.se");
    PhoneNumber person1Number = new PhoneNumber("+11111111");
    members.add(new Member("a", person1Name, person1Email, person1Number, time.getCurrentDay()));
    members.get(0).addCredits(500.0);
    // Person 2
    Name person2Name = new Name("Peter", "Bertsson");
    Email person2Email = new Email("Peter@Bertsson.se");
    PhoneNumber person2Number = new PhoneNumber("+22222222");
    members.add(new Member("b", person2Name, person2Email, person2Number, time.getCurrentDay()));
    // Person 3
    Name person3Name = new Name("Stig", "Hermansson");
    Email person3Email = new Email("Stig@Hermansson.se");
    PhoneNumber person3Number = new PhoneNumber("+333333333");
    members.add(new Member("c", person3Name, person3Email, person3Number, time.getCurrentDay()));
    // Person 4
    Name person4Name = new Name("Kurt", "Vonnegut");
    Email person4Email = new Email("Kurt@Vonnegut.se");
    PhoneNumber person4Number = new PhoneNumber("+444444444");
    members.add(new Member("d", person4Name, person4Email, person4Number, time.getCurrentDay()));
    // Item 1
    ItemName item1Name = new ItemName("Item1");
    ShortDescription item1Desc = new ShortDescription("This is the short description for Item 1");
    ItemType item1Type = ItemType.Tool;
    Member item1Owner = members.get(0);
    item1Owner.addItem(new Item(item1Name, 50.0, item1Type, item1Desc, item1Owner, time.getCurrentDay()));
    // Item 2
    ItemName item2Name = new ItemName("Item2");
    ShortDescription item2Desc = new ShortDescription("This is the short description for Item 2");
    ItemType item2Type = ItemType.Tool;
    Member item2Owner = members.get(0);
    item2Owner.addItem(new Item(item2Name, 10.0, item2Type, item2Desc, item2Owner, time.getCurrentDay()));
    // Item 3
    ItemName item3Name = new ItemName("Small car");
    ShortDescription item3Desc = new ShortDescription("A very small car, perfect for driving on sidewalks");
    ItemType item3Type = ItemType.Vehicle;
    Member item3Owner = members.get(2);
    item3Owner.addItem(new Item(item3Name, 75.0, item3Type, item3Desc, item3Owner, time.getCurrentDay()));
    // Item 4
    ItemName item4Name = new ItemName("Toy car ");
    ShortDescription item4Desc = new ShortDescription("Toy car to distract annoying kids with");
    ItemType item4Type = ItemType.Toy;
    Member item4Owner = members.get(1);
    item4Owner.addItem(new Item(item4Name, 5.0, item4Type, item4Desc, item4Owner, time.getCurrentDay()));
    // Item 5
    ItemName item5Name = new ItemName("Call Of Duty: Modern Warfare 2");
    ShortDescription item5Desc = new ShortDescription("Best game ever made");
    ItemType item5Type = ItemType.Game;
    Member item5Owner = members.get(1);
    item5Owner.addItem(new Item(item5Name, 500.0, item5Type, item5Desc, item5Owner, time.getCurrentDay()));

    ArrayList<Item> items = new ArrayList<Item>();
    items.add(new Item(item1Name, 50.0, item1Type, item1Desc, item1Owner, time.getCurrentDay()));
    items.add(new Item(item2Name, 10.0, item2Type, item2Desc, item2Owner, time.getCurrentDay()));
    items.add(new Item(item3Name, 75.0, item3Type, item3Desc, item3Owner, time.getCurrentDay()));
    items.add(new Item(item4Name, 5.0, item4Type, item4Desc, item4Owner, time.getCurrentDay()));
    items.add(new Item(item5Name, 500.0, item5Type, item5Desc, item5Owner, time.getCurrentDay()));

    Context context = new Context(items);
    SearchCriteria criteria = new SearchCriteria();

    System.out.println("Searching for items with cost less than 50.0");
    context.setStrategy(new CostSearchStrategy());
    criteria.setMaxPrice(50);
    ArrayList<Item> costResult = context.search(criteria);
    for (int i = 0; i < costResult.size(); i++) {
      System.out.println(costResult.get(i).getName().getItemNameAsString());
    }
    System.out.println();

    System.out.println("Searching for items that contains 'ca' in their name");
    context.setStrategy(new NameSearchStrategy());
    criteria.setName("ca");
    ArrayList<Item> nameResult = context.search(criteria);
    for (int i = 0; i < nameResult.size(); i++) {
      System.out.println(nameResult.get(i).getName().getItemNameAsString());
    }
  }
}