package model.patterns.observer
import model.patterns.observer.{IObserver, ISubject}

import scala.collection.mutable.ListBuffer


abstract class AbstractSubject extends ISubject {

  private val observers: ListBuffer[IObserver]= ListBuffer()

  override def attach(observer: IObserver): Unit = observers += observer

  override def notifyObservers(response: Any): Unit = {
    observers.foreach(o => o.update(this,response))
  }
}
