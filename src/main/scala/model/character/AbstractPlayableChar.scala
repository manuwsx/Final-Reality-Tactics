package model.character

import model.usables.{IUsables, IWeapon}

import scala.collection.mutable

abstract class AbstractPlayableChar(charId:String, name: String, hp: Int, defense: Int, weight: Int, var weaponSlot: IWeapon, val inventory: mutable.Set[IUsables]) extends AbstractCharacter(charId, name, hp, defense, weight) with IPlayableCharacter {

  override def getWeaponSlot: IWeapon = weaponSlot

  override def setWeaponSlot(weapon: IWeapon): Unit = {
    weaponSlot=weapon
  }

  override def getInventory: mutable.Set[IUsables] = inventory

  override def getTotalWeight: Int = this.getWeight + weaponSlot.getWeight
  
  
}
