package model.character.playable

import model.character.ICharacter
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Interface for a Playable Character
 */
trait IPlayableCharacter extends ICharacter{

  /**
   *
   * @return The weapon the character has equipped
   */
  def getWeaponSlot: IWeapon

  /**
   * Sets the weapon a character has equipped
   * @param weapon the weapon to equip
   */
  def setWeaponSlot(weapon: IWeapon): Unit

  /**
   *
   * @return A set with the items a character has
   */
  def getInventory: mutable.Set[IItems]
  
}
