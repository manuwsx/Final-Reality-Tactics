package model.character

import model.usables.{IUsables, IWeapon}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

abstract class MagicPlayableChar(val charId: String, val name: String, var hp: Int, val defense: Int, val weight: Int, var mp: Int, var weaponSlot: IWeapon, val inventory:Set[IUsables]) extends IPlayableCharacter{
  

  def getWeaponSlot: IWeapon = weaponSlot

  def setWeaponSlot(weapon: IWeapon): Unit = {
    weaponSlot = weapon
  }


  override def id: String = charId

  override def toJson: JsObject = {
    JsObj(
      "id" -> charId,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> hp.toString),
        JsObj("name" -> "def", "value" -> defense.toString),
        JsObj("name" -> "weight", "value" -> weight.toString),
        JsObj("name" -> "mp", "value" -> mp.toString)
      ),
      "img" -> (name+".gif")
    )
  }

}
