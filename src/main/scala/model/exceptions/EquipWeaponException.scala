package model.exceptions

import model.character.playable.IPlayableCharacter
import model.items.weapon.IWeapon

class EquipWeaponException(unit:IPlayableCharacter, weapon: IWeapon) extends Exception(s"${unit.getName} can't equip ${weapon.getName}"){

}
