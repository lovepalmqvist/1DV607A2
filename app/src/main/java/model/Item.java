package model;

import java.time.LocalDate;
import model.modeltypes.ItemName;
import model.modeltypes.ItemType;

/**
 * Item class.
 */
public class Item {
  private String shortDescription;
  private ItemName name; 
  private LocalDate creationDate;
  private Integer costPerDay;
  private Member owner;
  private ItemType type;

  Item(String name, Integer costPerDay, ItemType type, String shortDesc, Member owner) {
    setName(name);
    setCostPerDay(costPerDay);
    setShortDesc(shortDesc);
    this.creationDate = LocalDate.now();
    this.owner = owner;
    this.type = type;
  }

  private void setName(String name) {
    ItemName itemName = new ItemName(name); 
    this.name = itemName;
  }

  public ItemName getName() {
    return name;
  }
  
  

  private void setShortDesc(String shortDesc) {
    this.shortDescription = shortDesc;
  }

  private void setCostPerDay(Integer costPerDay) {
    this.costPerDay = costPerDay;
  }

}


