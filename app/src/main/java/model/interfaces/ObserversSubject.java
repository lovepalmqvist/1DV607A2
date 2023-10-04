package model.interfaces;

/**
 * .
 */
public interface ObserversSubject {
  void registerObserver(Observering observer);

  void removeObserver(Observering observer);

  void notifyObservers();
}
