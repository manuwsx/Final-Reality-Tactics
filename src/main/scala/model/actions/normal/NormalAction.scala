package model.actions.normal

import model.actions.AbstractAction
import model.items.IItems
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

/**
 * Represents an abstract Normal Action
 * @param name the name of the action
 * @param actionId the id of the action
 */
abstract class NormalAction(name:String, actionId: String) extends AbstractAction(name, actionId) with INormalAction {
  

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "Attack/Move→".concat(name)
  )
}
