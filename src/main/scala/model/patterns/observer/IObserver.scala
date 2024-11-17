package model.patterns.observer

import model.patterns.observer.ISubject

trait IObserver {

  /**
   * updates the program according to the changes to the subject
   * @param subject the subject that this observer is watching
   * @param response  the change that happened to the subject
   */
  def update(subject: ISubject, response: Any): Unit

}
