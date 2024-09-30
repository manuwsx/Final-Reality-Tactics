package model.usables

import model.character.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class MagicWeapon(val weaponId: String, val name: String, val atk: Int, val weight: Int, val magicAtk: Int, var owner: IPlayableCharacter) extends IUsables with IWeapon {

  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }
  
  def getOwner: IPlayableCharacter= owner
  
  def setOwner(character: IPlayableCharacter): Unit= {
    owner=character
  }
}
