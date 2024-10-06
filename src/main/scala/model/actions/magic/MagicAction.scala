package model.actions.magic

import model.actions.AbstractAction
import model.items.IItems
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

/**
 * Represents an abstract Magic Action
 * @param name the name of the action
 * @param actionId the id of the action
 */
abstract class MagicAction(name: String, actionId: String) extends AbstractAction(name, actionId) with IMagicAction {
  

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "magic→".concat(name)
  )

}
