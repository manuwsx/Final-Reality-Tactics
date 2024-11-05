package model.character

import api.{GameObject, Source, Target}
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage,WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}

/**
 * Interface for a Character
 */
trait ICharacter extends GameObject with Target with Source{

  /**
   *
   * @return the name of the character
   */
  def getName: String

  /**
   *
   * @return the hp of the character
   */
  def getHp: Int

  /**
   * Sets the defense of a character to newDef
   * @param newDef The defense value to set
   */
  def setDefense(newDef: Int): Unit

  /**
   * Sets the hp of the character to newHp if it is positive; 0 if newHp is negative
   * @param newHp The hp value to set
   */
  def setHp(newHp: Int): Unit

  /**
   * 
   * @return The defense of the character
   */
  def getDefense: Int

  /**
   * 
   * @return The weight of the character
   */
  def getWeight: Int

  /**
   * 
   * @return The total weight of the character
   */
  def getTotalWeight: Double

  /**
   * 
   * @return the atk of the character
   */
  def getAtk: Int

  def attackExecuteByEnemy(source: Enemy): Unit

  def attackExecuteByArcher(source: Archer): Unit

  def attackExecuteByKnight(source: Knight): Unit

  def attackExecuteByThief(source: Thief): Unit

  def attackExecuteByBlackMage(source: BlackMage): Unit

  def attackExecuteByWhiteMage(source: WhiteMage): Unit

  /**
   * Checks if a unit is alive or not
   * @return True if it is alive, false if not
   */
  def alive: Boolean
}
