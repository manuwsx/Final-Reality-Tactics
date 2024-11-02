package model.panel

import api.{GameObject, Target}
import model.character.ICharacter

import scala.collection.mutable

/**
 * Interface for panels in the game
 */
trait IPanel extends GameObject  with Target{

  /**
   *
   * @return The x coordinate of the panel
   */
  def getX: Int

  /**
   *
   * @return The y coordinate of the panel
   */
  def getY: Int

  /**
   *
   * @return A set with the characters on the panel
   */
  def getUnitList: mutable.Set[ICharacter]

  /**
   *
   * @return A set with the adjacent panels
   */
  def getSidePanels: mutable.Set[IPanel]

  /**
   * Checks if a panel "a" is adjacent
   * @param a the panel we want to check
   * @return true if "a" is adjacent, false if not
   */
  def isAdjacent(a: IPanel): Boolean

  /**
   * Adds a character to the set of units on the panel
   * @param character the character we want to add
   */
  def addUnit(character: ICharacter): Unit

  /**
   * Removes a character from the set of units on the panel
   * @param unit the character we want to remove
   */
  def removeUnit(unit: ICharacter): Unit

  /**
   * Adds a panel to the set of adjacent panels
   * @param panel the panel we want to add
   */
  def addSidePanel(panel: IPanel): Unit
}
