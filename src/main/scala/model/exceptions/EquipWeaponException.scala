package model.exceptions

import model.character.playable.IPlayableCharacter
import model.items.weapon.IWeapon

/**
 * Represents an exception that is thrown when a Playable Character tries to equip an incompatible weapon
 * @param unit the character that equips a weapon
 * @param weapon the weapon to equip
 */
class EquipWeaponException(unit:IPlayableCharacter, weapon: IWeapon) extends Exception(s"${unit.getName} can't equip ${weapon.getName}"){

}
