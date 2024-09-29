package model.actions

import model.utilizables.IUsables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

abstract class ItemAction(val name: String, val actionId: String, var usables: mutable.Set[IUsables]) extends IActions {

  override def id: String= actionId

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "item→".concat(name),
    "targets" -> JsArr(usables.map(_.toJson))
  )

}
