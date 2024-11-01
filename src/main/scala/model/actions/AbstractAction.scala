package model.actions

/**
 * Represents an Abstract Action
 * @param name the name of the action
 * @param actionId the id of the action
 */
abstract class AbstractAction(private val name: String) extends IAction {

  protected val actionId: String
  
  override def id: String = actionId
  
  
  override def getName: String= name

}
