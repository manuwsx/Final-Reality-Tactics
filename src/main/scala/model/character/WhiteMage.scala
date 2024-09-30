package model.character

import model.usables.{IUsables, IWeapon}

class WhiteMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot:IWeapon, inventory: Set[IUsables]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot, inventory){

}
