package model.character

import model.utilizables.IUsables

class Knight(charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IUsables, inventory:Set[IUsables]) extends PhysPlayableChar (charId, image, name, hp, defense, weight, weaponSlot, inventory){

}
