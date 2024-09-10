package model.playableCharacter

import model.utilizables.IUtilizables
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

abstract class magicPlayableChar (val charId: String, val image: String, val name: String, var hp: Int, val defense: Int, val weight: Int, var mp: Int, var weaponSlot: IUtilizables, val inventory:Set[IUtilizables]) extends IPlayableCharacter{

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
      "img" -> image
    )
  }

}
