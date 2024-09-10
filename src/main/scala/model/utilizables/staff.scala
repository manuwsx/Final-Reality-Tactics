package model.utilizables

import model.playableCharacter.IPlayableCharacter

class staff (weaponId: String, name: String, atk: Int, weight: Int, magicAtk: Int, owner: IPlayableCharacter) extends magicWeapon (weaponId, name, atk, weight, magicAtk, owner){

}
