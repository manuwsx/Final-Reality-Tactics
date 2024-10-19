package model.exceptions

import model.character.ICharacter
import model.panel.IPanel

class MoveException(p: IPanel, unit: ICharacter) extends Exception(s"${unit.getName} can't move to panel with coordinates ${p.getX.toString}, ${p.getY.toString}"){

}
