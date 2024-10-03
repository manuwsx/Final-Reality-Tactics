package model.items.potion

import model.items.potion.IPotion
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract potion
 * @param name the name of the potion
 * @param potId the id of the potion
 */
abstract class AbstractPotion(private val name: String, private val potId: String) extends IPotion {

  override def getName: String = name

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }
}
