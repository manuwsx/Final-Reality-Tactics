package model.character.playable

import model.character.ICharacter
import model.items.IItems
import model.items.potion.IPotion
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
   * @return A set with the weapons a character has
   */
  def getWeaponInventory: mutable.Set[IWeapon]

  /**
   * 
   * @return A set with the potions a character has
   */
  def getPotionInventory: mutable.Set[IPotion]

  /**
   * 
   * @return The max Hp of a character
   */
  def getMaxHp:Int

  /**
   * Checks if a character has a weapon equipped
   * @return True if it does, false if not
   */
  def weaponEquipped: Boolean
  
  
  
}
