package api

import model.actions.IAction

trait Source extends GameObject {
  

  /** The actions that the source can perform. */
  var actions: List[IAction]

  /**
   * 
   * @return A list with the actions a source can perform.
   */
  def getActions: List[IAction]

  /** Finds an action by its id. */
  def findActionById(id: String): IAction

  /** Performs an action on a target. */
  def doAction(action: IAction, target: Target): Unit
  
  
}
