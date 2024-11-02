package model.character.playable

import model.character.AbstractCharacter
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

/**
 * Represents an Abstract Playable Character
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 * @param weaponSlot The weapon the character has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has                      
 */
abstract class AbstractPlayableChar(charId:String, name: String, hp: Int, defense: Int, weight: Int, protected var weaponSlot: Option[IWeapon], protected val weaponInventory: mutable.Set[IWeapon],  protected val potionInventory: mutable.Set[IPotion]) extends AbstractCharacter(charId, name, hp, defense, weight) with IPlayableCharacter {

  /** The max HP of a character*/
  private val maxHp: Int=hp

  override def getWeaponSlot: Option[IWeapon] = weaponSlot

  override def getTotalWeight: Double = 
    if (weaponSlot.isDefined) {
      this.getWeight + 0.5*weaponSlot.get.getWeight
    }else{
      this.getWeight
    }

  override def getAtk: Int = {
    if (weaponSlot.isDefined){
      weaponSlot.get.getAtk
    }else{
      0
    }
  }

  override def getPotionInventory: mutable.Set[IPotion] = potionInventory

  override def getWeaponInventory: mutable.Set[IWeapon] = weaponInventory
  
  def setWeaponSlot(weapon: IWeapon): Unit= {
    weaponSlot= Some(weapon)
  }
  
}
