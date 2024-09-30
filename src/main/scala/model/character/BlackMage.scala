package model.character

import model.usables.{IUsables, IWeapon}

import scala.collection.mutable

class BlackMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot: IWeapon, inventory: mutable.Set[IUsables]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot, inventory){

}
