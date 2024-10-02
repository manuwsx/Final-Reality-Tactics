package model.turn

import model.character.ICharacter

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

trait ITurnScheduler {
  
  def getActionBars: mutable.Map[ICharacter, Int]
  
  def getCharActionBar(c: ICharacter): Int
  

  def addUnit(c: ICharacter): Unit

  def removeUnit(c: ICharacter): Unit

  def maxActionBar: Int

  def resetActionBar(c: ICharacter): Unit

  def increaseAll(n: Int): Unit

  def filledActionBar(c: ICharacter): Boolean

  def allReadyUnits: ArrayBuffer[ICharacter]

  def nextUnit: ICharacter

}
