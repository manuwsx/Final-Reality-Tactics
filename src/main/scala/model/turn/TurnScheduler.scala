package model.turn

import model.character.ICharacter

import scala.collection.immutable.ListMap
import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a Turn Scheduler
 */
class TurnScheduler extends ITurnScheduler {
  /**  A map that where the keys are the characters in the Turn Scheduler and the values are their action bars*/
  private val actionBars: mutable.Map[ICharacter, Int]= mutable.Map()

  override def getActionBars: mutable.Map[ICharacter, Int] = actionBars

  override def getCharActionBar(character: ICharacter): Int = actionBars(character)

  override def addUnit(character: ICharacter): Unit = {
    if (character.getTotalWeight <= 100){
      actionBars += (character -> (100 - character.getTotalWeight))
    }else{
      actionBars += (character -> 0)
    }
  }


  override def removeUnit(character: ICharacter): Unit={
    actionBars -= character
  }

  override def maxActionBar: Int={
    actionBars.maxBy(_._2)._2
  }

  override def resetActionBar(c: ICharacter): Unit={
    if (actionBars(c)>=100){
      actionBars(c)= actionBars(c)-100
    }else{
      actionBars(c)=0
    }
  }

  override def increaseAll(n: Int): Unit={
    for ((k,v) <- actionBars){
      actionBars(k)=v+n
    }
  }

  override def filledActionBar(c: ICharacter): Boolean = {
    if ( actionBars(c) >= 100){
      true
    }else{
      false
    }
  }

  override def allReadyUnits: ArrayBuffer[ICharacter]= {
    val sortedActionBars= ListMap(actionBars.toSeq.sortWith(_._2 > _._2):_*)
    val readyUnits: ArrayBuffer[ICharacter]= ArrayBuffer()
    for((k,v) <- sortedActionBars){
      if (v>=100){
        readyUnits += k
      }
    }
    readyUnits
  }

  override def nextUnit: ICharacter = {
    actionBars.maxBy(_._2)._1
  }


}
