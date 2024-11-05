package model.exceptions

import model.actions.IAction
import model.character.ICharacter

class AliveException(unit: ICharacter) extends Exception(s"${unit.getName} can't receive actions because it's dead"){

}
