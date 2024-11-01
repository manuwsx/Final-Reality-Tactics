package model.actions.normal

import api.Source
import model.actions.normal.NormalAction
import model.character.ICharacter

import scala.sys.process.ProcessBuilder

/**
 * Represents an Attack action
 *
 * @param name the name of the action
 * @param actionId the id of the action
 */
class Attack(name: String) extends NormalAction(name){
  
  override protected val actionId="1"

  //no se si esta bien
   
  
}
