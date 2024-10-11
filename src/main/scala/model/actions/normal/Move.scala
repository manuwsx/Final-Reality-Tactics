package model.actions.normal

import model.actions.normal.NormalAction
import model.character.ICharacter
import model.panel.IPanel

/**
 * Represents a Move action
 *
 * @param name the name of the action
 * @param actionId the id of the action
 */
class Move(name:String, actionId: String) extends NormalAction(name, actionId) {

  
  
  //no se si esta bien implementado xd, la verdad estoy muy perdido; ayuda en la coevaluacion plis
  /**
   * 
   * @param character the character that moves
   * @param panel the panel where the character moves to
   */
  override def action(character: ICharacter, target: IPanel):Unit={
    target.addUnit(character)
    for(sidePanel <- target.getSidePanels){
      sidepanel.removeUnit(character)
    }
  }

}
