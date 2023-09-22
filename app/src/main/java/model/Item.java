package model;
import java.time.LocalDate;


public class Item {
  private String shortDescription;
  private String name; 
  private LocalDate creationDate;
  private Integer costPerDay;
  private Member owner;
  private ItemType type;

  Item (String name, Integer costPerDay, ItemType type, String shortDesc, Member owner) {
    setName(name);
    setCostPerDay(costPerDay);
    setShortDesc(shortDesc);
    this.creationDate = LocalDate.now();
    this.owner = owner;
    this.type = type;
  }

  private void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  private void setShortDesc(String shortDesc) {
    this.shortDescription = shortDesc;
  }

  private void setCostPerDay(Integer costPerDay) {
    this.costPerDay = costPerDay;
  }

}


