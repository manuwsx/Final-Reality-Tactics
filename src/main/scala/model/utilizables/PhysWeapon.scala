package model.utilizables

import model.character.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class PhysWeapon(val weaponId: String, val name: String, val atk: Int, val weight: Int, val owner: IPlayableCharacter) extends IUsables{


  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }
}
