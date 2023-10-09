package model.interfaces;

/**
 * ObserversSubject interface.
 */
public interface ObserversSubject {
  void registerObserver(Observering observer);

  void removeObserver(Observering observer);

  void notifyObservers();
}
