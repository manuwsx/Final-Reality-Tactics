package model.patterns

/**
 * Interface for an observer
 */
trait IObserver {

  /**
   * updates the program according to the changes to the subject
   * @param subject the subject that this observer is watching
   */
  def update(subject: ISubject): Unit

}
