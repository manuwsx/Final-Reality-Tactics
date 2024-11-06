package model.exceptions

import model.character.ICharacter

/**
 * Represents an exception that is thrown when a dead character tries to do an action
 * @param unit the dead character
 */
class HpException(unit: ICharacter) extends Exception(s"${unit.getName} can't do actions because it has negative Hp or 0 Hp"){

}
