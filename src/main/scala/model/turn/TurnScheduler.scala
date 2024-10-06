package model.turn

import model.character.ICharacter

import scala.collection.immutable.ListMap
import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a Turn Scheduler
 */
class TurnScheduler extends ITurnScheduler {
  /**  A map where the keys are the characters in the Turn Scheduler and the values are their action bars*/
  private val actionBars: mutable.Map[ICharacter, Double]= mutable.Map()

  /**  A map where the keys are the characters in the Turn Scheduler and the values are their max action bars*/
  private val maxActionBars: mutable.Map[ICharacter, Double]= mutable.Map()

  override def getActionBars: mutable.Map[ICharacter, Double] = actionBars

  override def getMaxActionBars: mutable.Map[ICharacter, Double] = maxActionBars

  override def getCharActionBar(character: ICharacter): Double = actionBars(character)

  override def addUnit(character: ICharacter): Unit = {
      actionBars += (character -> 0)
      maxActionBars += (character -> character.getTotalWeight)
  }


  override def removeUnit(character: ICharacter): Unit={
    actionBars -= character
    maxActionBars -= character
  }

  override def getCharMaxActionBar(character: ICharacter): Double ={
    maxActionBars(character)
  }

  override def resetActionBar(c: ICharacter): Unit={
    actionBars(c)=0

  }

  override def increaseAll(n: Double): Unit={
    for ((k,v) <- actionBars){
      actionBars(k)=v+n
    }
  }

  override def filledActionBar(c: ICharacter): Boolean = {
    if ( actionBars(c) >= maxActionBars(c)){
      true
    }else{
      false
    }
  }

  override def allReadyUnits: ArrayBuffer[ICharacter]= {
    val actionBarSurplus: mutable.Map[ICharacter, Double]=mutable.Map() //mapa donde la llave son personajes y las claves son el resultado de su action bar - max action bar
    val readyUnits : ArrayBuffer[ICharacter]= ArrayBuffer() //array buffer a retornar que tiene a los personajes ordenados de mayor a menor prioridad
    for ((k,v) <- actionBars){
      actionBarSurplus += (k -> (v-maxActionBars(k)))
    }
    val sortedActionBarSurplus = ListMap(actionBarSurplus.toSeq.sortWith(_._2 > _._2):_*) //mismo mapa de arriba pero ordenado de mayor a menor segun action bar - max action bar
    for((k,v) <- sortedActionBarSurplus){ //en este for se insertan aquellos personajes que pueden actuar
      if (v>=0.0){
        readyUnits += k
      }
    }
    readyUnits
  }

  override def nextUnit: Option[ICharacter] = {
    if (allReadyUnits.isEmpty){
      None
    }else{
      Some(allReadyUnits(0))
    }
  }


}
