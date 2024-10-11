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
class Attack(name: String, actionId: String) extends NormalAction(name, actionId){

  //no se si esta bien
  override def act(source: ICharacter, target: ICharacter): Unit ={
    target.setHp(source.getAtk-target.getDefense)
  } 
  
}
