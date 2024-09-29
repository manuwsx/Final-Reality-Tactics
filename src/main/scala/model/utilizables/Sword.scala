package model.utilizables

import model.character.IPlayableCharacter

class Sword(weaponId: String, name: String, atk: Int, weight: Int, owner: IPlayableCharacter) extends PhysWeapon (weaponId, name, atk, weight, owner) {

}
