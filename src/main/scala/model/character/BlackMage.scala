package model.character

import model.utilizables.IUsables

class BlackMage(charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot: IUsables, inventory: Set[IUsables]) extends MagicPlayableChar (charId, image, name, hp, defense, weight, mp, weaponSlot, inventory){

}
