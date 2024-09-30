package model.usables
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class Potion(val name: String, val potId: String) extends IPotion {

  override def getName: String = name

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }
}
