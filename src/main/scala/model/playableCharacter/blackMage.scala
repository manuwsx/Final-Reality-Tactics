package model.playableCharacter

import model.utilizables.IUtilizables

class blackMage (charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot: IUtilizables, inventory: Set[IUtilizables]) extends magicPlayableChar (charId, image, name, hp, defense, weight, mp, weaponSlot, inventory){

}
