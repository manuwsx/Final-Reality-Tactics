package model.actions

import api.{GameObject, Source, Target}
import model.character.ICharacter 

/**
 * Interface for an Action
 */
trait IAction extends GameObject{

  /**
   * 
   * @return the name of the action
   */
  def getName: String
  
  def act(source: ICharacter, target: Target): Unit
}
