package model.usables

import model.character.IPlayableCharacter

class Sword(weaponId: String, name: String, atk: Int, weight: Int, owner: IPlayableCharacter) extends PhysicalWeapon (weaponId, name, atk, weight, owner) {

}
