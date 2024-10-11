package model.character

import api.{GameObject, Source, Target}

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
  
  def getAtk: Int

}
