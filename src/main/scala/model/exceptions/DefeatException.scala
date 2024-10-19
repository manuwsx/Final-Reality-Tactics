package model.exceptions

import model.actions.IAction
import model.character.ICharacter

class DefeatException(action:IAction, unit: ICharacter) extends Exception(s"${unit.getName} can't receive ${action.getName}"){

}
