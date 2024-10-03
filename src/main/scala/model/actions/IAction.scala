package model.actions

import api.GameObject

/**
 * Interface for an Action
 */
trait IAction extends GameObject{

  /**
   * 
   * @return the name of the action
   */
  def getName: String
}
