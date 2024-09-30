package model.usables
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class Potions(val name: String, val potId: String) extends IUsables with IPotion {

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }


}
