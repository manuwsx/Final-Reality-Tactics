package model.character

import model.usables.{IUsables, IWeapon}

class Archer(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IWeapon, inventory:Set[IUsables]) extends PhysPlayableChar (charId, name, hp, defense, weight, weaponSlot, inventory){

  

}
