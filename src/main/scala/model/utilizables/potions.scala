package model.utilizables
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class potions (val name: String, val potId: String) extends IUtilizables {

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }


}
