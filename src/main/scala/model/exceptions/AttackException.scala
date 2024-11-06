package model.exceptions

import model.character.playable.IPlayableCharacter

/**
 * Represents an exception that is thrown when a character tries to attack but doesn't have a weapon equipped
 * @param unit the unit that attacks
 */
class AttackException(unit:IPlayableCharacter) extends Exception(s"${unit.getName} can't attack because it doesn't have a weapon equipped"){

}
