package model.utilizables

import model.playableCharacter.IPlayableCharacter

class wand (weaponId: String, name: String, atk: Int, weight: Int, magicAtk: Int, owner: IPlayableCharacter) extends magicWeapon (weaponId, name, atk, weight, magicAtk, owner){

}
