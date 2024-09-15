package model.actions
import spray.json.JsObject

import model.utilizables.IUtilizables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

abstract class magicAction(val name: String, val actionId: String) extends IActions {

  override def id: String = actionId

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "magic→".concat(name)
  )

}
