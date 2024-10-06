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
  def getWeaponSlot: Option[IWeapon]
  

  /**
   *
   * @return A set with the items a character has
   */
  def getInventory: mutable.Set[IItems]
  
  
}
