package model.character

import model.character.INpc
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

class Enemy(charId: String, name: String, hp: Int, val atk: Int, defense: Int, weight: Int) extends AbstractCharacter(charId, name, hp, defense, weight) with INpc{

  override def getAtk: Int= atk

  override def toJson: JsObject = {
    JsObj(
      "id" -> charId,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> hp.toString),
        JsObj("name" -> "atk", "value" -> atk.toString),
        JsObj("name" -> "def", "value" -> defense.toString),
        JsObj("name" -> "weight", "value" -> weight.toString)
      ),
      "img" -> (name+".gif")
    )
  }

  override def getTotalWeight: Int = weight

}
