package model.character

import model.usables.{IUsables, IWeapon}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal
import scala.collection.mutable

abstract class MagicPlayableChar(charId: String, name: String, hp: Int, defense: Int, weight: Int, var mp: Int, weaponSlot: IWeapon, inventory: mutable.Set[IUsables]) extends AbstractPlayableChar(charId, name, hp, defense, weight, weaponSlot, inventory){
  
  def getMp: Int= mp
  
  def setMp(newMP: Int): Unit={
    mp=newMP
  }

  override def toJson: JsObject = {
    JsObj(
      "id" -> charId,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> hp.toString),
        JsObj("name" -> "atk", "value" -> weaponSlot.getAtk.toString),
        JsObj("name" -> "def", "value" -> defense.toString),
        JsObj("name" -> "mp", "value" -> mp.toString)
      ),
      "img" -> (name+".gif")
    )
  }

}
