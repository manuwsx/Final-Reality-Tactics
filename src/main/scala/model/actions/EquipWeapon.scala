package model.actions

import model.usables.{IUsables, IWeapon}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

class EquipWeapon(name: String, actionId: String, var weapons: mutable.Set[IWeapon]) extends ItemAction(name, actionId) {
  
  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "category→EquipWeapon",
    "targets" -> JsArr(weapons.map(_.toJson))
  )
}
