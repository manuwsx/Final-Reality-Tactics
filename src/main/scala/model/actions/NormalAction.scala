package model.actions

import model.usables.IUsables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

abstract class NormalAction(name:String, actionId: String) extends AbstractAction(name, actionId) {
  

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "Attack/Move→".concat(name)
  )
}
