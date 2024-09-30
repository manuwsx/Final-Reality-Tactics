package model.actions

import model.usables.{IPotion, IUsables}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

class ConsumePotion(name: String, actionId: String, var potions: mutable.Set[IPotion]) extends ItemAction(name, actionId){

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "category→DrinkPotion",
    "targets" -> JsArr(potions.map(_.toJson))
  )
  

}
