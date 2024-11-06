package model.exceptions

import model.character.ICharacter
import model.panel.IPanel

/**
 * Represent an exception that is thrown when a character tries to move to a panel that is not adjacent to the character
 * @param p the objective panel
 * @param unit the character that moves
 */
class MoveException(p: IPanel, unit: ICharacter) extends Exception(s"${unit.getName} can't move to panel with coordinates ${p.getX.toString}, ${p.getY.toString}"){

}
