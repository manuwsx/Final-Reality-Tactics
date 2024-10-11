package model.actions.normal

import api.Target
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
  override def act(source: ICharacter, target: IPanel):Unit ={
    target.addUnit(source)
    for(sidePanel <- target.getSidePanels){
      sidePanel.removeUnit(source)
    }
  }

}
