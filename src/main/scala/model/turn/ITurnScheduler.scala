package model.turn

import model.character.ICharacter

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer


/**
 * Interface for the Turn Scheduler
 */
trait ITurnScheduler {

  /**
   *
   * @return A map where the keys are characters and the values are their action bars
   */
  def getActionBars: mutable.Map[ICharacter, Int]

  /**
   * Gets a character's action bar
   * @param c the character
   * @return the character's action bar
   */
  def getCharActionBar(c: ICharacter): Int

  /**
   * Adds a unit to the Turn Scheduler
   * @param c the unit to add
   */
  def addUnit(c: ICharacter): Unit

  /**
   * Removes a unit from the Turn Scheduler
   * @param c the unit to remove
   */
  def removeUnit(c: ICharacter): Unit

  /**
   *
   * @return The maximum action bar of all the characters in the Turn Scheduler
   */
  def maxActionBar: Int

  /**
   * Resets a character's action bar to 0 if their action bar is lower than 100; if it is bigger than 100 resets to 100-action bar
   * @param c the character to reset
   */
  def resetActionBar(c: ICharacter): Unit

  /**
   * Increases every character's action bar by n
   * @param n the increment to the action bars
   */
  def increaseAll(n: Int): Unit

  /**
   * Checks if a character has their action bar filled
   * @param c the character to check
   * @return true if it is filled, false if not
   */
  def filledActionBar(c: ICharacter): Boolean

  /**
   *
   * @return An ArrayBuffer with the characters that have a filled action bar by descending order
   */
  def allReadyUnits: ArrayBuffer[ICharacter]

  /**
   * Determines which unit should act next
   * @return the unit that can act
   */
  def nextUnit: ICharacter

}
