package model.utilizables

import model.playableCharacter.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class magicWeapon (val weaponId: String, val name: String, val atk: Int, val weight: Int, val magicAtk: Int, val owner: IPlayableCharacter) extends IUtilizables{

  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }
}
