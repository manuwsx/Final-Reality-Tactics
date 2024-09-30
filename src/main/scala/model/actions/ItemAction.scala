package model.actions

import model.usables.IUsables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

abstract class ItemAction(name: String, actionId: String) extends AbstractAction(name, actionId) {
  
}
