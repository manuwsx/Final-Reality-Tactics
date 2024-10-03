package model.character.playable

import model.character.AbstractCharacter
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents an Abstract Playable Character
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 * @param weaponSlot The weapon the character has equipped
 * @param inventory The inventory of the character
 */
abstract class AbstractPlayableChar(charId:String, name: String, hp: Int, defense: Int, weight: Int,private var weaponSlot: IWeapon, private val inventory: mutable.Set[IItems]) extends AbstractCharacter(charId, name, hp, defense, weight) with IPlayableCharacter {

  override def getWeaponSlot: IWeapon = weaponSlot

  override def setWeaponSlot(weapon: IWeapon): Unit = {
    weaponSlot=weapon
  }

  override def getInventory: mutable.Set[IItems] = inventory

  override def getTotalWeight: Int = this.getWeight + weaponSlot.getWeight
  
  
}
