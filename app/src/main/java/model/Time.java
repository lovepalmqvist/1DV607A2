package model;

import java.util.ArrayList;
import model.interfaces.Observering;
import model.interfaces.ObserversSubject;

/**
 * Time class, implements ObserversSubject interface.
 */
public class Time implements ObserversSubject {
  private int currentDay;
  private ArrayList<Observering> observers;

  /**
   * Time constructor.
   */

  public Time() {
    this.observers = new ArrayList<>();
    this.currentDay = 0;
  }

  public int getCurrentDay() {
    return currentDay;
  }

  public void advanceDay() {
    currentDay++;
    notifyObservers();
  }

  @Override
  public void registerObserver(Observering observer) {
    observers.add(observer);
  }

  @Override
  public void removeObserver(Observering observer) {
    observers.remove(observer);
  }

  @Override
  public void notifyObservers() {
    for (Observering observer : observers) {
      observer.update(currentDay);
    }
  }

  public void addConctract(Contract contract) {
    observers.add(contract);
  }
}
