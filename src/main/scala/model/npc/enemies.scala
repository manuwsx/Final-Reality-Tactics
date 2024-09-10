package model.npc
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util. SprayJson. given_Conversion_String_JsVal

class enemies (val charId: String, val image: String, val name: String, var hp: Int, val atk: Int, val defense: Int, val weight: Int) extends INpc{

  override def id: String = charId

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
      "img" -> image
    )
  }


}
