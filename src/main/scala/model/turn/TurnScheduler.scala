package model.turn

import model.character.ICharacter

import scala.collection.immutable.ListMap
import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer


class TurnScheduler extends ITurnScheduler {
  var actionBars: mutable.Map[ICharacter, Int]= mutable.Map()  //mapa con las barras de accion los personajes en el turn scheduler

  // la idea es que las barras de accion sea un diccionario donde la llave es personaje
  // y la clave sea un entero que tiene el valor de la barra de accion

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
    actionBars.maxBy(_._2)._1 //se elije la unidad que tenga la mayor barra de accion
  }


}
