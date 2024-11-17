package model.patterns.observer

import model.patterns.observer.IObserver

/**
 * Interface for an observable object
 */
trait ISubject {

  /**
   * adds an observer to the list of subscribers of this observable object
   * @param observer the observer to add
   */
  def attach(observer: IObserver): Unit

  /**
   * notifies the observers of a change
   * @param response the change that happened
   */
  def notifyObservers(response: Any): Unit
}
