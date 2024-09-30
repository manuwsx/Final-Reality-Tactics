package model.character

import model.usables.{IUsables, IWeapon}

import scala.collection.mutable

class Archer(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IWeapon, inventory:mutable.Set[IUsables]) extends PhysPlayableChar (charId, name, hp, defense, weight, weaponSlot, inventory){

  

}
