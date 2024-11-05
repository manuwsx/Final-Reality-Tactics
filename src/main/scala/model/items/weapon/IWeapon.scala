package model.items.weapon

import api.Target
import model.character.playable.IPlayableCharacter
import model.items.IItems

/**
 * Interface for weapons
 */
trait IWeapon extends IItems with Target{

  /**
   * 
   * @return The name of the weapon
   */
  def getName: String

  /**
   * 
   * @return the atk of the weapon
   */
  def getAtk: Int

  /**
   * 
   * @return the weight of the weapon
   */
  def getWeight: Int

  /**
   * 
   * @return the owner of the weapon
   */
  def getOwner: IPlayableCharacter

  /**
   * Sets the owner of the weapon
   * @param character the owner of the weapon
   */
  def setOwner(character: IPlayableCharacter): Unit

  /**
   *
   * @return the magic atk of the weapon
   */
  def getMagicAtk: Int

  /**
   *
   * @return true if the weapon is a magical weapon, false if not
   */
  def isMagicWeapon: Boolean

}
