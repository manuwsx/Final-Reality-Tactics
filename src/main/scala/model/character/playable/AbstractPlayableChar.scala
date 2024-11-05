package model.character.playable

import model.character.AbstractCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{ManaException, PurificationException, TargetException}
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

  for (weapon<- weaponInventory){
    weapon.setOwner(this)
  }

  /** The max HP of a character*/
  private val maxHp: Int=hp

  override def getMaxHp: Int= maxHp
  
  override def weaponEquipped: Boolean={
    if (weaponSlot.isDefined){
      true
    }else{
      false
    }
  }
  
  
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


  override def healExecuteByWhiteMage(source: WhiteMage): Unit = {
    if (source.getMp<15){
      throw new ManaException(source)
    }
    val healing: Int= (maxHp*0.2).floor.toInt + (source.getWeaponSlot.get.getMagicAtk/4) //la cantidad de hp que se cura
    if (this.getHp+ healing>maxHp){
      this.setHp(maxHp)
    }else{
      this.setHp(this.getHp+healing)//nuevo hp = actual + 20% maxHp (piso) +magicDamage/4
    } 
    source.setMp(source.getMp-15) //el costo del hechizo es 15 mp
  }

  override def thunderExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException

  override def purificationExecuteByWhiteMage(source: WhiteMage): Unit = throw new PurificationException

  //exception por si un personaje jugable quiere atacar a un aliado
  override def attackExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def attackExecuteByKnight(source: Knight): Unit = throw new TargetException
  override def attackExecuteByThief(source: Thief): Unit = throw new TargetException
  override def attackExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException
}
