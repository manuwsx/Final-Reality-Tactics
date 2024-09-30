package model.usables

import model.character.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class Weapon(val weaponId: String, val name: String, val atk: Int, val weight: Int, var owner:IPlayableCharacter) extends IWeapon {

  override def getName: String = name

  override def getAtk: Int = atk

  override def getWeight: Int = weight

  def getOwner: IPlayableCharacter = owner

  def setOwner(character: IPlayableCharacter): Unit = {
    owner = character
  }

  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }

}
