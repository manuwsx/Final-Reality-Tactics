package model.actions

abstract class AbstractAction(val name: String, val actionId: String) extends IAction {

  override def id: String = actionId
  
  override def getName: String= name

}
