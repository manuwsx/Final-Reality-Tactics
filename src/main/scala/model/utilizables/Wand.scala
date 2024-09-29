package model.utilizables

import model.character.IPlayableCharacter

class Wand(weaponId: String, name: String, atk: Int, weight: Int, magicAtk: Int, owner: IPlayableCharacter) extends MagicWeapon (weaponId, name, atk, weight, magicAtk, owner){

}
