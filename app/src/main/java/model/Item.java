package model;

import java.time.LocalDate;
import model.enums.ItemType;
import model.modeltypes.ItemName;
import model.enums.ItemType;
import model.modeltypes.ShortDescription;

/**
 * Item class.
 */
public class Item {
  private ShortDescription shortDescription;
  private ItemName name; 
  private LocalDate creationDate;
  private Double costPerDay;
  private Member owner;
  private ItemType type;

  public Item(ItemName name, Double costPerDay, ItemType type, ShortDescription shortDesc, Member owner) {
    setName(name);
    setCostPerDay(costPerDay);
    setShortDesc(shortDesc);
    this.creationDate = LocalDate.now();
    this.owner = owner;
    this.type = type;
  }

  private void setName(ItemName name) {
    this.name = name;
  }

  public ItemName getName() {
    return name;
  }
  
  

  private void setShortDesc(ShortDescription shortDesc) {
    this.shortDescription = shortDesc;
  }

  private void setCostPerDay(Double costPerDay) {
    this.costPerDay = costPerDay;
  }

}


