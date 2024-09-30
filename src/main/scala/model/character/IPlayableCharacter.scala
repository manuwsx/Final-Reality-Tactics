package model.character

import model.usables.{IUsables, IWeapon}

import scala.collection.mutable


trait IPlayableCharacter extends ICharacter{
  
  def getWeaponSlot: IWeapon
  
  def setWeaponSlot(weapon: IWeapon): Unit
  
  def getInventory: mutable.Set[IUsables]
  
}
