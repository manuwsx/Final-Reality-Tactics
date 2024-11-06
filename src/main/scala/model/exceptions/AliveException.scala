package model.exceptions

import model.actions.IAction
import model.character.ICharacter


/**
 * Represents an exception that is thrown when a dead character is the target of an action
 * @param unit the dead unit
 */
class AliveException(unit: ICharacter) extends Exception(s"${unit.getName} can't receive actions because it's dead"){

}
