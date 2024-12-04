package model.patterns
import model.patterns.ISubject
import scala.collection.mutable.ListBuffer


abstract class AbstractSubject extends ISubject {

  private val observers: ListBuffer[IObserver]= ListBuffer()

  override def attach(observer: IObserver): Unit = observers += observer

  override def notifyObservers(): Unit = {
    observers.foreach(o => o.update)
  }
}
