package api

import model.actions.IAction

trait Source extends GameObject {

  /** The name of the source. */
  val name: String

  /** The actions that the source can perform. */
  val actions: List[IAction]

  /** Finds an action by its id. */
  def findActionById(id: String): IAction

  /** Performs an action on a target. */
  def doAction(action: IAction, target: Target): Unit
  
  
}
