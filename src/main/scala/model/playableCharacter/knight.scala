package model.playableCharacter

import model.utilizables.IUtilizables

class knight (charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IUtilizables, inventory:Set[IUtilizables]) extends physPlayableChar (charId, image, name, hp, defense, weight, weaponSlot, inventory){

}
