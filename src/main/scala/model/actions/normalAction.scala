package model.actions

import model.utilizables.IUtilizables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

abstract class normalAction(val name:String, val actionId: String) extends IActions {

  override def id: String = actionId

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "attackMove→".concat(name)
  )
}
